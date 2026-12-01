const orderRepository = require('../repository/orderRepository');
const menuRepository = require('../repository/menuRepository');
const loyaltyRepository = require('../repository/loyaltyRepository');
const db = require('../db/database');
const { formatPrice, now } = require('../utils/helpers');
const {
  TAX_RATE_FOOD,
  TAX_RATE_DRINK,
  HAPPY_HOUR_START,
  HAPPY_HOUR_END,
  HAPPY_HOUR_DISCOUNT,
  POINTS_PER_EURO,
  POINTS_THRESHOLD,
  LOYALTY_DISCOUNT,
  SIZE_MULTIPLIERS,
  ORDER_STATUSES,
  CATEGORIES,
} = require('../config');

// used for stats caching
let _statsCache = null;

/**
 * Sauvegarde la commande et ses items en base de données
 */
function saveOrderToDatabase(
  orderData,
  subtotal,
  tax,
  discountAmount,
  tip,
  total
) {
  const financialTotals = {
    subtotal,
    tax,
    discountAmount,
    discountType: orderData.discount_type,
    tip,
    total,
  };

  const orderId = orderRepository.createOrder(
    orderData,
    financialTotals,
    now()
  );

  for (const item of orderData.items) {
    const orderItemId = orderRepository.createOrderItem(
      orderId,
      item.menu_item_id,
      item.size,
      item.quantity,
      item.unit_price,
      item.notes
    );

    if (item._supplements) {
      for (const supplement of item._supplements) {
        orderRepository.createOrderItemSupplement(
          orderItemId,
          supplement.id,
          supplement.price
        );
      }
    }
  }

  console.log(
    `[ORDER] New order #${orderId} for ${orderData.customer_name} - Total: ${total}€`
  );
  _statsCache = null;

  return orderId;
}

/**
 * Gère le gain de points de fidélité après achat
 */
function updateLoyaltyPoints(customerName, total) {
  const earnedPoints = Math.floor(total * POINTS_PER_EURO);
  const existingCard = loyaltyRepository.getLoyaltyCard(customerName);

  if (existingCard) {
    loyaltyRepository.updateLoyaltyPoints(existingCard.id, earnedPoints);
  } else {
    loyaltyRepository.createLoyaltyCard(customerName, earnedPoints);
  }
}

/**
 * Prépare l'objet de réponse final
 */
function finalizeOrderObject(
  orderData,
  orderId,
  subtotal,
  tax,
  discountAmount,
  tip,
  total
) {
  return {
    ...orderData,
    id: orderId,
    status: 'pending',
    subtotal,
    tax,
    discount_amount: discountAmount,
    tip,
    total,
  };
}

function processOrder(orderData) {
  const executeTransaction = db.transaction(() => {
    validateOrderData(orderData);

    // 1. Préparation et calculs de base
    enrichItemsWithMenuData(orderData.items);
    const subtotal = calculateSubtotal(orderData.items);
    const tax = calculateTax(orderData.items);

    // 2. Calcul des bonus/malus
    const discountAmount = calculateDiscount(orderData, subtotal);
    const tip = orderData.tip > 0 ? orderData.tip : 0;
    const total = formatPrice(subtotal + tax - discountAmount + tip);

    // 3. Sauvegarde et effets de bord
    const orderId = saveOrderToDatabase(
      orderData,
      subtotal,
      tax,
      discountAmount,
      tip,
      total
    );
    updateLoyaltyPoints(orderData.customer_name, total);

    // 4. Nettoyage et retour
    return finalizeOrderObject(
      orderData,
      orderId,
      subtotal,
      tax,
      discountAmount,
      tip,
      total
    );
  });

  return executeTransaction();
}

//Validation & préparation
function validateOrderData(orderData) {
  if (!orderData.customer_name?.trim())
    throw new Error('Customer name is required');
  if (!orderData.items?.length)
    throw new Error('Order must contain at least one item');
}

function enrichItemsWithMenuData(items) {
  for (const item of items) {
    const menuItem = menuRepository.getMenuItem(item.menu_item_id);
    if (!menuItem) throw new Error(`Menu item ${item.menu_item_id} not found`);
    if (!menuItem.available)
      throw new Error(`Menu item ${menuItem.name} is not available`);

    item.menuItem = menuItem;
    item.size = item.size || 'M';
    item.quantity = item.quantity || 1;
  }
}

//Calcul financier
function calculateSubtotal(items) {
  let subtotal = 0;
  for (const item of items) {
    const basePrice = item.menuItem.base_price;
    const multiplier = SIZE_MULTIPLIERS[item.size] || 1;
    let itemPrice = basePrice * multiplier;

    // Gestion des suppléments
    if (item.supplements?.length > 0) {
      item._supplements = [];
      for (const suppId of item.supplements) {
        const supp = menuRepository.getSupplement(suppId);
        if (supp?.available) {
          itemPrice += supp.price;
          item._supplements.push(supp);
        }
      }
    }
    item.unit_price = formatPrice(itemPrice);
    subtotal += itemPrice * item.quantity;
  }
  return formatPrice(subtotal);
}

function calculateTax(items) {
  const tax = items.reduce((acc, item) => {
    const isDrink = [CATEGORIES.HOT_DRINKS, CATEGORIES.COLD_DRINKS].includes(
      item.menuItem.category
    );
    const rate = isDrink ? TAX_RATE_DRINK : TAX_RATE_FOOD;
    return acc + item.unit_price * item.quantity * rate;
  }, 0);
  return formatPrice(tax);
}

//Remises
function applyLoyaltyDiscount(customerName, subtotal) {
  const loyaltyCard = loyaltyRepository.getLoyaltyCard(customerName);

  if (loyaltyCard && loyaltyCard.points >= POINTS_THRESHOLD) {
    // Note : Le "side-effect" (déduction des points) reste ici pour l'instant
    loyaltyRepository.deductLoyaltyPoints(loyaltyCard.id, POINTS_THRESHOLD);
    return subtotal * LOYALTY_DISCOUNT;
  }

  return 0;
}

function calculateDiscount(orderData, subtotal) {
  const type = orderData.discount_type;
  const val = orderData.discount_value;
  let discount = 0;

  if (type === 'percentage' && val > 0 && val <= 100)
    discount = subtotal * (val / 100);
  else if (type === 'fixed' && val > 0) discount = Math.min(val, subtotal);
  else if (type === 'student') discount = subtotal * 0.1;
  else if (type === 'happy_hour')
    discount = getHappyHourDiscount(orderData.items);
  else if (type === 'loyalty')
    discount = applyLoyaltyDiscount(orderData.customer_name, subtotal);

  return formatPrice(discount);
}

function getHappyHourDiscount(items) {
  const hour = new Date().getHours();
  if (hour < HAPPY_HOUR_START || hour >= HAPPY_HOUR_END) return 0;

  return items.reduce((acc, item) => {
    if (item.menuItem.category !== CATEGORIES.COLD_DRINKS) return acc;
    return acc + item.unit_price * item.quantity * HAPPY_HOUR_DISCOUNT;
  }, 0);
}

function getOrder(id) {
  let order = orderRepository.getOrder(id);
  if (!order) return null;

  let items = orderRepository.getOrderItemsWithMenuData(order.id);
  for (const item of items) {
    item.supplements = orderRepository.getOrderItemSupplementsWithData(item.id);
  }
  order.items = items;
  return order;
}

function getAllOrders(status, limit, offset) {
  return orderRepository.getAllOrders(status, limit, offset);
}

function updateOrderStatus(id, newStatus) {
  if (!ORDER_STATUSES.includes(newStatus)) {
    throw new Error('Invalid status: ' + newStatus);
  }
  let order = orderRepository.getOrder(id);
  if (!order) {
    throw new Error('Order not found');
  }
  // no validation of status transitions (can go from delivered to pending)
  orderRepository.updateOrderStatus(id, newStatus, now());
  order.status = newStatus;
  return order;
}

// this function calculates the total but ALSO updates the order in the database
// the name doesn't suggest this side effect
function calculateTotal(orderId) {
  let order = orderRepository.getOrder(orderId);
  if (!order) return null;

  let items = orderRepository.getItemsForOrder(orderId);

  let subtotal = 0;
  let tax = 0;
  for (const item of items) {
    let itemTotal = item.unit_price * item.quantity;
    subtotal += itemTotal;
    // tax calculation duplicated here (different rounding than processOrder!)
    if (item.category === 'hot_drinks' || item.category === 'cold_drinks') {
      tax += itemTotal * 0.2;
    } else {
      tax += itemTotal * 0.055;
    }
  }

  let total = subtotal + tax - order.discount_amount + order.tip;

  // sneaky side effect: updates the database
  orderRepository.updateOrderTotals(
    orderId,
    formatPrice(subtotal),
    Math.round(tax * 100) / 100,
    formatPrice(total),
    now()
  );

  return {
    subtotal: formatPrice(subtotal),
    tax: Math.round(tax * 100) / 100,
    total: formatPrice(total),
  };
}

function cancelOrder(id) {
  let order = orderRepository.getOrder(id);
  if (!order) {
    throw new Error('Order not found');
  }
  if (order.status === 'delivered') {
    throw new Error('Cannot cancel a delivered order');
  }
  orderRepository.updateOrderStatus(id, 'cancelled', now());

  // refund loyalty points... but only if order used loyalty discount
  if (order.discount_type === 'loyalty') {
    loyaltyRepository.updateLoyaltyPointsByName(
      order.customer_name,
      POINTS_THRESHOLD
    );
  }

  return { id: id, status: 'cancelled' };
}

function getStats(startDate, endDate) {
  // BUG: global mutable variable used for "caching"
  // concurrent requests can get inconsistent data
  _statsCache = {};
  _statsCache.generating = true;

  // revenue
  _statsCache.revenue = orderRepository.getRevenueStats(startDate, endDate);

  // popular items
  _statsCache.popularItems = orderRepository.getPopularItems(10);

  // average order value
  let avgResult = orderRepository.getAverageOrderValueStats(startDate, endDate);
  _statsCache.averageOrderValue = avgResult
    ? formatPrice(avgResult.avg_total || 0)
    : 0;

  // discount usage
  _statsCache.discounts = orderRepository.getDiscountStats(startDate, endDate);

  // peak hours (recalculates from scratch every time!)
  let allOrders = orderRepository.getAllOrdersCreatedAt();
  let hourCounts = {};
  for (const order of allOrders) {
    let hour = new Date(order.created_at).getHours();
    if (!hourCounts[hour]) hourCounts[hour] = 0;
    hourCounts[hour]++;
  }
  _statsCache.peakHours = hourCounts;

  _statsCache.generating = false;
  return _statsCache;
}

module.exports = {
  processOrder,
  getOrder,
  getAllOrders,
  updateOrderStatus,
  calculateTotal,
  cancelOrder,
  getStats,
};
