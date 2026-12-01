process.env.DB_PATH = ':memory:';

const db = require('../../src/db/database');

describe('Database Foreign Key Constraints', () => {
  beforeEach(() => {
    // Clear the tables before each test
    db.prepare('DELETE FROM order_item_supplements').run();
    db.prepare('DELETE FROM order_items').run();
    db.prepare('DELETE FROM orders').run();
    db.prepare('DELETE FROM menu_items').run();
    db.prepare('DELETE FROM supplements').run();
  });

  it('should reject an order_item with a non-existent order_id', () => {
    // We attempt to insert an order_item pointing to order_id 9999 (which does not exist)
    const insertFn = () => {
      db.prepare(
        'INSERT INTO order_items (order_id, menu_item_id, size, quantity, unit_price) VALUES (?, ?, ?, ?, ?)'
      ).run(9999, 1, 'M', 1, 2.0);
    };

    expect(insertFn).toThrow(/FOREIGN KEY constraint failed/);
  });

  it('should reject an order_item_supplement with a non-existent order_item_id', () => {
    // We attempt to insert an order_item_supplement pointing to order_item_id 9999 (which does not exist)
    const insertFn = () => {
      db.prepare(
        'INSERT INTO order_item_supplements (order_item_id, supplement_id, price) VALUES (?, ?, ?)'
      ).run(9999, 1, 1.0);
    };

    expect(insertFn).toThrow(/FOREIGN KEY constraint failed/);
  });
});
