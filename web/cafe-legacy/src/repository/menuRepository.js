const db = require('../db/database');
const { CATEGORIES } = require('../config');

function getAllMenuItems(category) {
  let query = 'SELECT * FROM menu_items WHERE available = 1';
  let params = [];
  if (category) {
    query += ' AND category = ?';
    params.push(category);
  }
  query += ' ORDER BY category, name';
  return db.prepare(query).all(...params);
}

function getMenuItem(id) {
  return db.prepare('SELECT * FROM menu_items WHERE id = ?').get(id);
}

function createMenuItem(data) {
  if (!data.name || !data.category || !data.base_price) {
    throw new Error('Name, category and base_price are required');
  }
  if (!Object.values(CATEGORIES).includes(data.category)) {
    throw new Error('Invalid category: ' + data.category);
  }
  let result = db
    .prepare(
      'INSERT INTO menu_items (name, category, base_price, available) VALUES (?, ?, ?, ?)'
    )
    .run(
      data.name,
      data.category,
      data.base_price,
      data.available !== undefined ? data.available : 1
    );
  return { id: result.lastInsertRowid, ...data };
}

function updateMenuItem(id, data) {
  let item = db.prepare('SELECT * FROM menu_items WHERE id = ?').get(id);
  if (!item) throw new Error('Menu item not found');

  let fields = [];
  let params = [];
  if (data.name !== undefined) {
    fields.push('name = ?');
    params.push(data.name);
  }
  if (data.category !== undefined) {
    fields.push('category = ?');
    params.push(data.category);
  }
  if (data.base_price !== undefined) {
    fields.push('base_price = ?');
    params.push(data.base_price);
  }
  if (data.available !== undefined) {
    fields.push('available = ?');
    params.push(data.available);
  }

  if (fields.length === 0) throw new Error('No fields to update');

  params.push(id);
  db.prepare(
    'UPDATE menu_items SET ' + fields.join(', ') + ' WHERE id = ?'
  ).run(...params);
  return { ...item, ...data };
}

function deleteMenuItem(id) {
  let item = db.prepare('SELECT * FROM menu_items WHERE id = ?').get(id);
  if (!item) throw new Error('Menu item not found');
  db.prepare('UPDATE menu_items SET available = 0 WHERE id = ?').run(id);
  return { id, deleted: true };
}

function getSupplements() {
  return db.prepare('SELECT * FROM supplements WHERE available = 1').all();
}

function getSupplement(id) {
  return db.prepare('SELECT * FROM supplements WHERE id = ?').get(id);
}

module.exports = {
  getAllMenuItems,
  getMenuItem,
  createMenuItem,
  updateMenuItem,
  deleteMenuItem,
  getSupplements,
  getSupplement,
};
