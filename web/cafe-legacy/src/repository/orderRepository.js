const db = require('../db/database');

function createOrder(orderData, totals, now) {
  const { subtotal, tax, discountAmount, discountType, tip, total } = totals;

  let result = db
    .prepare(
      'INSERT INTO orders (customer_name, status, subtotal, tax, discount_amount, discount_type, tip, total, notes, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)'
    )
    .run(
      orderData.customer_name,
      'pending',
      subtotal,
      tax,
      discountAmount,
      discountType || null,
      tip,
      total,
      orderData.notes || null,
      now,
      now
    );
  return result.lastInsertRowid;
}

function createOrderItem(
  orderId,
  menuItemId,
  size,
  quantity,
  unitPrice,
  notes
) {
  let itemResult = db
    .prepare(
      'INSERT INTO order_items (order_id, menu_item_id, size, quantity, unit_price, notes) VALUES (?, ?, ?, ?, ?, ?)'
    )
    .run(orderId, menuItemId, size, quantity, unitPrice, notes || null);
  return itemResult.lastInsertRowid;
}

function createOrderItemSupplement(orderItemId, supplementId, price) {
  return db
    .prepare(
      'INSERT INTO order_item_supplements (order_item_id, supplement_id, price) VALUES (?, ?, ?)'
    )
    .run(orderItemId, supplementId, price);
}

function getOrder(id) {
  return db.prepare('SELECT * FROM orders WHERE id = ?').get(id);
}

function getOrderItemsWithMenuData(orderId) {
  return db
    .prepare(
      'SELECT oi.*, mi.name, mi.category FROM order_items oi JOIN menu_items mi ON oi.menu_item_id = mi.id WHERE oi.order_id = ?'
    )
    .all(orderId);
}

function getOrderItemSupplementsWithData(orderItemId) {
  return db
    .prepare(
      'SELECT ois.*, s.name FROM order_item_supplements ois JOIN supplements s ON ois.supplement_id = s.id WHERE ois.order_item_id = ?'
    )
    .all(orderItemId);
}

function getAllOrders(status, limit, offset) {
  let query = 'SELECT * FROM orders';
  let countQuery = 'SELECT COUNT(*) as total FROM orders';
  let params = [];
  if (status) {
    query += ' WHERE status = ?';
    countQuery += ' WHERE status = ?';
    params.push(status);
  }
  query += ' ORDER BY created_at DESC, id DESC';
  if (limit) {
    query += ' LIMIT ?';
    params.push(limit);
  }
  if (offset) {
    query += ' OFFSET ?';
    params.push(offset);
  }

  const data = db.prepare(query).all(...params);
  const totalResult = db.prepare(countQuery).get(...(status ? [status] : []));

  return {
    data,
    total: totalResult.total,
  };
}

function updateOrderStatus(id, newStatus, now) {
  return db
    .prepare('UPDATE orders SET status = ?, updated_at = ? WHERE id = ?')
    .run(newStatus, now, id);
}

function updateOrderTotals(id, subtotal, tax, total, now) {
  return db
    .prepare(
      'UPDATE orders SET subtotal = ?, tax = ?, total = ?, updated_at = ? WHERE id = ?'
    )
    .run(subtotal, tax, total, now, id);
}

function getItemsForOrder(orderId) {
  return db
    .prepare(
      'SELECT oi.*, mi.category FROM order_items oi JOIN menu_items mi ON oi.menu_item_id = mi.id WHERE oi.order_id = ?'
    )
    .all(orderId);
}

function getRevenueStats(startDate, endDate) {
  let revenueQuery =
    "SELECT date(created_at) as day, SUM(total) as revenue, COUNT(*) as order_count FROM orders WHERE status != 'cancelled'";
  let params = [];
  if (startDate) {
    revenueQuery += ' AND date(created_at) >= ?';
    params.push(startDate);
  }
  if (endDate) {
    revenueQuery += ' AND date(created_at) <= ?';
    params.push(endDate);
  }
  revenueQuery += ' GROUP BY date(created_at) ORDER BY day DESC';
  return db.prepare(revenueQuery).all(...params);
}

function getAverageOrderValueStats(startDate, endDate) {
  let avgQuery =
    "SELECT AVG(total) as avg_total FROM orders WHERE status != 'cancelled'";
  let avgParams = [];
  if (startDate) {
    avgQuery += ' AND date(created_at) >= ?';
    avgParams.push(startDate);
  }
  if (endDate) {
    avgQuery += ' AND date(created_at) <= ?';
    avgParams.push(endDate);
  }
  return db.prepare(avgQuery).get(...avgParams);
}

function getDiscountStats(startDate, endDate) {
  let discountQuery =
    "SELECT discount_type, COUNT(*) as count, SUM(discount_amount) as total_discount FROM orders WHERE discount_type IS NOT NULL AND status != 'cancelled'";
  let discountParams = [];
  if (startDate) {
    discountQuery += ' AND date(created_at) >= ?';
    discountParams.push(startDate);
  }
  if (endDate) {
    discountQuery += ' AND date(created_at) <= ?';
    discountParams.push(endDate);
  }
  discountQuery += ' GROUP BY discount_type';
  return db.prepare(discountQuery).all(...discountParams);
}

function getAllOrdersCreatedAt() {
  return db
    .prepare("SELECT created_at FROM orders WHERE status != 'cancelled'")
    .all();
}

function getPopularItems(limit) {
  let query = `
    SELECT mi.*, COUNT(oi.id) as order_count, SUM(oi.quantity) as total_quantity
    FROM menu_items mi
    JOIN order_items oi ON mi.id = oi.menu_item_id
    JOIN orders o ON oi.order_id = o.id
    WHERE o.status != 'cancelled'
    GROUP BY mi.id
    ORDER BY total_quantity DESC
    LIMIT ?
  `;
  return db.prepare(query).all(limit || 10);
}

module.exports = {
  createOrder,
  createOrderItem,
  createOrderItemSupplement,
  getOrder,
  getOrderItemsWithMenuData,
  getOrderItemSupplementsWithData,
  getAllOrders,
  updateOrderStatus,
  updateOrderTotals,
  getItemsForOrder,
  getRevenueStats,
  getAverageOrderValueStats,
  getDiscountStats,
  getAllOrdersCreatedAt,
  getPopularItems,
};
