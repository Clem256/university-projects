process.env.DB_PATH = ':memory:';

const orderService = require('../../src/services/orderService');
const db = require('../../src/db/database');
const menuService = require('../../src/services/menuService');
const orderRepository = require('../../src/repository/orderRepository');

describe('Order Service', () => {
  beforeEach(() => {
    db.prepare('DELETE FROM order_item_supplements').run();
    db.prepare('DELETE FROM order_items').run();
    db.prepare('DELETE FROM orders').run();
    db.prepare('DELETE FROM loyalty_cards').run();
    db.prepare('DELETE FROM menu_items').run();
  });

  describe('processOrder', () => {
    it('should create an order with correct subtotal and taxes', () => {
      const item = menuService.createMenuItem({
        name: 'Coffee',
        category: 'hot_drinks',
        base_price: 2.0,
      });

      const orderData = {
        customer_name: 'Alice',
        items: [{ menu_item_id: item.id, quantity: 2, size: 'M' }],
      };

      const order = orderService.processOrder(orderData);

      // base_price 2.00 * multiplier 1.3 (M size) = 2.60
      // qty 2 -> 5.20
      expect(order.subtotal).toBeCloseTo(5.2, 2);
      expect(order.tax).toBeCloseTo(5.2 * 0.2, 2); // 20% on hot drinks
      expect(order.total).toBeCloseTo(5.2 + 5.2 * 0.2, 2);
    });

    it('should calculate percentage discount on subtotal only (might fail due to bug)', () => {
      const item = menuService.createMenuItem({
        name: 'Sandwich',
        category: 'sandwiches',
        base_price: 5.0,
      });

      const orderData = {
        customer_name: 'Bob',
        items: [{ menu_item_id: item.id, quantity: 1, size: 'S' }], // size: S -> mult 1
        discount_type: 'percentage',
        discount_value: 10, // 10%
      };

      const order = orderService.processOrder(orderData);

      // 10% of 5.00 should be 0.50.
      // If buggy logic applies to subtotal + tax (5.00 + 0.275 = 5.275), it will be 0.5275 (0.53)
      expect(order.discount_amount).toBeCloseTo(0.5, 2);
    });

    it('should fail if no customer_name is provided', () => {
      expect(() => orderService.processOrder({ items: [] })).toThrow(
        'Customer name is required'
      );
    });

    it('should compute loyalty points properly', () => {
      const item = menuService.createMenuItem({
        name: 'Soup',
        category: 'snacks',
        base_price: 10.0,
      });
      const orderData = {
        customer_name: 'Loyal Charlie',
        items: [{ menu_item_id: item.id, quantity: 1, size: 'S' }],
      };

      orderService.processOrder(orderData);

      const loyaltyCard = db
        .prepare('SELECT * FROM loyalty_cards WHERE customer_name = ?')
        .get('Loyal Charlie');
      expect(loyaltyCard).toBeDefined();
      expect(loyaltyCard.points).toBeGreaterThan(0);
    });

    describe('Transaction Failure Paths', () => {
      it('should not store the order and not change loyalty points if inserting an order item fails', () => {
        // Setup initial loyalty points to verify they don't change
        db.prepare(
          'INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
        ).run('TestUser1', 50);

        const item = menuService.createMenuItem({
          name: 'Coffee',
          category: 'hot_drinks',
          base_price: 2.0,
        });

        const orderData = {
          customer_name: 'TestUser1',
          items: [{ menu_item_id: item.id, quantity: 1, size: 'M' }],
        };

        const createOrderItemSpy = jest
          .spyOn(orderRepository, 'createOrderItem')
          .mockImplementation(() => {
            throw new Error('Database Error creating order item');
          });

        expect(() => orderService.processOrder(orderData)).toThrow(
          'Database Error creating order item'
        );

        // Verify order is not saved
        const orders = db
          .prepare('SELECT * FROM orders WHERE customer_name = ?')
          .all('TestUser1');
        expect(orders.length).toBe(0);

        // Verify order items are not saved
        const orderItems = db.prepare('SELECT * FROM order_items').all();
        expect(orderItems.length).toBe(0);

        // Verify loyalty points are unchanged
        const loyaltyCard = db
          .prepare('SELECT * FROM loyalty_cards WHERE customer_name = ?')
          .get('TestUser1');
        expect(loyaltyCard.points).toBe(50);

        createOrderItemSpy.mockRestore();
      });

      it('should not partially store the order and items if inserting a supplement fails', () => {
        const item = menuService.createMenuItem({
          name: 'Sandwich',
          category: 'sandwiches',
          base_price: 5.0,
        });

        const supplementId = db
          .prepare('INSERT INTO supplements (name, price) VALUES (?, ?)')
          .run('Cheese', 1.0).lastInsertRowid;

        const orderData = {
          customer_name: 'TestUser2',
          items: [
            {
              menu_item_id: item.id,
              quantity: 1,
              size: 'M',
              supplements: [supplementId],
            },
          ],
        };

        const createOrderItemSupplementSpy = jest
          .spyOn(orderRepository, 'createOrderItemSupplement')
          .mockImplementation(() => {
            throw new Error('Database Error creating order item supplement');
          });

        expect(() => orderService.processOrder(orderData)).toThrow(
          'Database Error creating order item supplement'
        );

        // Verify order is not saved
        const orders = db
          .prepare('SELECT * FROM orders WHERE customer_name = ?')
          .all('TestUser2');
        expect(orders.length).toBe(0);

        // Verify order items are not saved
        const orderItems = db.prepare('SELECT * FROM order_items').all();
        expect(orderItems.length).toBe(0);

        createOrderItemSupplementSpy.mockRestore();
      });
    });
  });

  describe('getOrder', () => {
    it('should retrieve a previously created order', () => {
      const item = menuService.createMenuItem({
        name: 'Donut',
        category: 'pastries',
        base_price: 1.5,
      });
      const orderData = {
        customer_name: 'Dave',
        items: [{ menu_item_id: item.id, quantity: 1, size: 'S' }],
      };
      const created = orderService.processOrder(orderData);

      const fetched = orderService.getOrder(created.id);
      expect(fetched.customer_name).toBe('Dave');
      expect(fetched.items.length).toBe(1);
      expect(fetched.items[0].name).toBe('Donut');
    });
  });

  describe('cancelOrder', () => {
    it('should refund loyalty points if used', () => {
      // Setup a user with points and create order using points
      db.prepare(
        'INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
      ).run('Eve', 50);
      const item = menuService.createMenuItem({
        name: 'Salad',
        category: 'snacks',
        base_price: 4.0,
      });

      const orderData = {
        customer_name: 'Eve',
        items: [{ menu_item_id: item.id }],
        discount_type: 'loyalty',
      };
      const order = orderService.processOrder(orderData);

      // Card points should be deducted to 0 + the new points earned
      orderService.cancelOrder(order.id);

      const card = db
        .prepare('SELECT points FROM loyalty_cards WHERE customer_name = ?')
        .get('Eve');
      // Assuming POINTS_THRESHOLD is 50, she gets 50 back + what she earned
      expect(card.points).toBeGreaterThanOrEqual(50);
    });
  });

  describe('getAllOrders', () => {
    it('should return paginated orders with total count', () => {
      const item = menuService.createMenuItem({
        name: 'Tea',
        category: 'hot_drinks',
        base_price: 1.5,
      });

      orderService.processOrder({
        customer_name: 'User 1',
        items: [{ menu_item_id: item.id, quantity: 1 }],
      });
      orderService.processOrder({
        customer_name: 'User 2',
        items: [{ menu_item_id: item.id, quantity: 1 }],
      });

      const result = orderService.getAllOrders(null, 1, 0);
      expect(result.data.length).toBe(1);
      expect(result.total).toBe(2);
      expect(result.data[0].customer_name).toBe('User 2'); // DESC order
    });
  });
});
