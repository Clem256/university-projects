const Database = require('better-sqlite3');
const path = require('path');

const DB_PATH = process.env.DB_PATH || './cafe.db';

// delete existing db
const fs = require('fs');
if (fs.existsSync(DB_PATH)) fs.unlinkSync(DB_PATH);

// this will recreate the schema
const db = require('./src/db/database');

// ========================================
// MENU ITEMS
// ========================================
const menuItems = [
  // Hot drinks
  { name: 'Espresso', category: 'hot_drinks', base_price: 2.0 },
  { name: 'Double Espresso', category: 'hot_drinks', base_price: 3.0 },
  { name: 'Americano', category: 'hot_drinks', base_price: 2.5 },
  { name: 'Latte', category: 'hot_drinks', base_price: 3.5 },
  { name: 'Cappuccino', category: 'hot_drinks', base_price: 3.5 },
  { name: 'Flat White', category: 'hot_drinks', base_price: 3.8 },
  { name: 'Mocha', category: 'hot_drinks', base_price: 4.2 },
  { name: 'Chocolat Chaud', category: 'hot_drinks', base_price: 3.5 },
  { name: 'Thé Earl Grey', category: 'hot_drinks', base_price: 2.8 },
  { name: 'Thé Vert Menthe', category: 'hot_drinks', base_price: 2.8 },
  { name: 'Infusion Camomille', category: 'hot_drinks', base_price: 2.8 },
  { name: 'Chai Latte', category: 'hot_drinks', base_price: 4.0 },

  // Cold drinks
  { name: 'Iced Latte', category: 'cold_drinks', base_price: 4.0 },
  { name: 'Iced Americano', category: 'cold_drinks', base_price: 3.5 },
  { name: 'Frappuccino', category: 'cold_drinks', base_price: 5.0 },
  { name: "Jus d'Orange Pressé", category: 'cold_drinks', base_price: 4.5 },
  { name: 'Limonade Maison', category: 'cold_drinks', base_price: 3.8 },
  { name: 'Smoothie Fruits Rouges', category: 'cold_drinks', base_price: 5.5 },
  { name: 'Eau Pétillante', category: 'cold_drinks', base_price: 2.0 },

  // Pastries
  { name: 'Croissant', category: 'pastries', base_price: 1.8 },
  { name: 'Pain au Chocolat', category: 'pastries', base_price: 2.0 },
  { name: 'Muffin Myrtille', category: 'pastries', base_price: 3.0 },
  { name: 'Cookie Chocolat', category: 'pastries', base_price: 2.5 },
  { name: 'Brownie', category: 'pastries', base_price: 3.5 },
  { name: 'Tarte Citron', category: 'pastries', base_price: 4.0 },
  { name: 'Cheesecake', category: 'pastries', base_price: 4.5 },
  { name: 'Scone', category: 'pastries', base_price: 2.8 },

  // Sandwiches
  { name: 'Jambon-Beurre', category: 'sandwiches', base_price: 4.5 },
  { name: 'Poulet Crudités', category: 'sandwiches', base_price: 5.5 },
  { name: 'Veggie Wrap', category: 'sandwiches', base_price: 5.0 },
  { name: 'Croque-Monsieur', category: 'sandwiches', base_price: 5.5 },
  { name: 'Club Sandwich', category: 'sandwiches', base_price: 6.5 },

  // Snacks
  { name: 'Granola Bar', category: 'snacks', base_price: 2.5 },
  { name: 'Salade de Fruits', category: 'snacks', base_price: 4.0 },
  { name: 'Yaourt Granola', category: 'snacks', base_price: 4.5 },
];

const insertMenu = db.prepare(
  'INSERT INTO menu_items (name, category, base_price) VALUES (?, ?, ?)'
);
for (const item of menuItems) {
  insertMenu.run(item.name, item.category, item.base_price);
}
console.log(`Inserted ${menuItems.length} menu items`);

// ========================================
// SUPPLEMENTS
// ========================================
const supplements = [
  { name: "Lait d'Avoine", price: 0.6 },
  { name: 'Lait de Soja', price: 0.5 },
  { name: "Lait d'Amande", price: 0.6 },
  { name: 'Shot Espresso', price: 0.8 },
  { name: 'Sirop Vanille', price: 0.5 },
  { name: 'Sirop Caramel', price: 0.5 },
  { name: 'Sirop Noisette', price: 0.5 },
  { name: 'Chantilly', price: 0.4 },
  { name: 'Cannelle', price: 0.2 },
];

const insertSupp = db.prepare(
  'INSERT INTO supplements (name, price) VALUES (?, ?)'
);
for (const supp of supplements) {
  insertSupp.run(supp.name, supp.price);
}
console.log(`Inserted ${supplements.length} supplements`);

// ========================================
// ORDERS (last 30 days)
// ========================================
const customerNames = [
  'Alice',
  'Bob',
  'Charlie',
  'Diana',
  'Emma',
  'Frank',
  'Grace',
  'Hugo',
  'Inès',
  'Jules',
  'Karim',
  'Léa',
  'Marie',
  'Nicolas',
  'Olivia',
  'Paul',
  'Quentin',
  'Rose',
  'Sarah',
  'Thomas',
  'Ugo',
  'Valérie',
  'William',
  'Yasmine',
  'Zoé',
];

const statuses = [
  'delivered',
  'delivered',
  'delivered',
  'delivered',
  'delivered',
  'delivered',
  'delivered',
  'cancelled',
  'ready',
  'preparing',
  'pending',
];

const discountTypes = [
  null,
  null,
  null,
  null,
  null,
  null,
  null,
  null,
  'percentage',
  'fixed',
  'student',
  'loyalty',
  'happy_hour',
];

const sizes = ['S', 'M', 'M', 'M', 'L'];
const hotDrinkIds = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12];
const coldDrinkIds = [13, 14, 15, 16, 17, 18, 19];
const foodIds = [
  20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35,
];
const allItemIds = [...hotDrinkIds, ...coldDrinkIds, ...foodIds];
const suppIds = [1, 2, 3, 4, 5, 6, 7, 8, 9];

const SIZE_MULTIPLIERS = { S: 1, M: 1.3, L: 1.6 };
const TAX_FOOD = 0.055;
const TAX_DRINK = 0.2;

function randomFrom(arr) {
  return arr[Math.floor(Math.random() * arr.length)];
}
function randomInt(min, max) {
  return Math.floor(Math.random() * (max - min + 1)) + min;
}

const insertOrder = db.prepare(
  'INSERT INTO orders (customer_name, status, subtotal, tax, discount_amount, discount_type, tip, total, notes, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)'
);
const insertOrderItem = db.prepare(
  'INSERT INTO order_items (order_id, menu_item_id, size, quantity, unit_price, notes) VALUES (?, ?, ?, ?, ?, ?)'
);
const insertOrderItemSupp = db.prepare(
  'INSERT INTO order_item_supplements (order_item_id, supplement_id, price) VALUES (?, ?, ?)'
);
const insertLoyalty = db.prepare(
  'INSERT OR IGNORE INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
);
const updateLoyalty = db.prepare(
  'UPDATE loyalty_cards SET points = points + ? WHERE customer_name = ?'
);

// create loyalty cards first
for (const name of customerNames) {
  insertLoyalty.run(name, randomInt(0, 80));
}

const allMenuItemsRaw = db.prepare('SELECT * FROM menu_items').all();
const allSuppsRaw = db.prepare('SELECT * FROM supplements').all();
const menuMap = {};
for (const item of allMenuItemsRaw) menuMap[item.id] = item;
const suppMap = {};
for (const supp of allSuppsRaw) suppMap[supp.id] = supp;

let orderCount = 0;
for (let dayOffset = 30; dayOffset >= 0; dayOffset--) {
  const date = new Date();
  date.setDate(date.getDate() - dayOffset);
  const ordersToday = randomInt(5, 20);

  for (let o = 0; o < ordersToday; o++) {
    const customer = randomFrom(customerNames);
    const status = randomFrom(statuses);
    const discountType = randomFrom(discountTypes);
    const itemCount = randomInt(1, 4);

    const hour = randomInt(7, 19);
    const minute = randomInt(0, 59);
    const orderDate = new Date(date);
    orderDate.setHours(hour, minute, randomInt(0, 59));
    const dateStr = orderDate.toISOString().replace('T', ' ').split('.')[0];

    let subtotal = 0;
    let tax = 0;
    const orderItems = [];

    for (let i = 0; i < itemCount; i++) {
      const menuItemId = randomFrom(allItemIds);
      const menuItem = menuMap[menuItemId];
      const size =
        menuItem.category === 'hot_drinks' ||
        menuItem.category === 'cold_drinks'
          ? randomFrom(sizes)
          : 'M';
      const quantity = randomInt(1, 2);
      let unitPrice = menuItem.base_price * SIZE_MULTIPLIERS[size];

      const itemSupps = [];
      if (
        (menuItem.category === 'hot_drinks' ||
          menuItem.category === 'cold_drinks') &&
        Math.random() > 0.6
      ) {
        const suppCount = randomInt(1, 2);
        for (let s = 0; s < suppCount; s++) {
          const suppId = randomFrom(suppIds);
          const supp = suppMap[suppId];
          unitPrice += supp.price;
          itemSupps.push({ supplement_id: suppId, price: supp.price });
        }
      }

      unitPrice = parseFloat(unitPrice.toFixed(2));
      const itemTotal = unitPrice * quantity;
      subtotal += itemTotal;

      if (
        menuItem.category === 'hot_drinks' ||
        menuItem.category === 'cold_drinks'
      ) {
        tax += itemTotal * TAX_DRINK;
      } else {
        tax += itemTotal * TAX_FOOD;
      }

      orderItems.push({
        menu_item_id: menuItemId,
        size,
        quantity,
        unit_price: unitPrice,
        supplements: itemSupps,
      });
    }

    subtotal = parseFloat(subtotal.toFixed(2));
    tax = parseFloat(tax.toFixed(2));

    let discountAmount = 0;
    let discountValue = null;
    if (discountType === 'percentage') {
      discountValue = randomFrom([5, 10, 15, 20]);
      // BUG replicated: discount on subtotal + tax
      discountAmount = (subtotal + tax) * (discountValue / 100);
    } else if (discountType === 'fixed') {
      discountAmount = randomFrom([1, 2, 3]);
    } else if (discountType === 'student') {
      discountAmount = subtotal * 0.1;
    } else if (discountType === 'loyalty') {
      discountAmount = subtotal * 0.1;
    } else if (discountType === 'happy_hour' && hour >= 14 && hour < 16) {
      for (const oi of orderItems) {
        const mi = menuMap[oi.menu_item_id];
        if (mi.category === 'cold_drinks') {
          discountAmount += oi.unit_price * oi.quantity * 0.2;
        }
      }
    }
    discountAmount = parseFloat(discountAmount.toFixed(2));

    const tip =
      Math.random() > 0.7 ? parseFloat((Math.random() * 3).toFixed(2)) : 0;
    const total = parseFloat(
      (subtotal + tax - discountAmount + tip).toFixed(2)
    );

    const result = insertOrder.run(
      customer,
      status,
      subtotal,
      tax,
      discountAmount,
      discountType,
      tip,
      total,
      null,
      dateStr,
      dateStr
    );
    const orderId = result.lastInsertRowid;

    for (const oi of orderItems) {
      const itemResult = insertOrderItem.run(
        orderId,
        oi.menu_item_id,
        oi.size,
        oi.quantity,
        oi.unit_price,
        null
      );
      for (const supp of oi.supplements) {
        insertOrderItemSupp.run(
          itemResult.lastInsertRowid,
          supp.supplement_id,
          supp.price
        );
      }
    }

    // update loyalty points
    const earnedPoints = Math.floor(total);
    updateLoyalty.run(earnedPoints, customer);

    orderCount++;
  }
}

console.log(`Created ${orderCount} orders over 30 days`);
console.log('Seed complete!');
