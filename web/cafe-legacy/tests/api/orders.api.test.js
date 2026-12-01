process.env.DB_PATH = ':memory:';

const request = require('supertest');
const express = require('express');
const { authenticate, API_TOKEN } = require('../../src/middleware/auth');
const centralizedErrorMiddleware = require('../../src/middleware/centralizedErrorMiddleware');
const db = require('../../src/db/database');
const menuService = require('../../src/services/menuService');

function createTestApp() {
  const app = express();
  app.use(express.json());
  app.use(authenticate);
  app.use('/api/orders', require('../../src/routes/orders'));
  app.use(centralizedErrorMiddleware);
  return app;
}

const app = createTestApp();
const validAuth = `Bearer ${API_TOKEN}`;

describe('Orders API', () => {
  beforeEach(() => {
    db.prepare('DELETE FROM order_item_supplements').run();
    db.prepare('DELETE FROM order_items').run();
    db.prepare('DELETE FROM orders').run();
    db.prepare('DELETE FROM loyalty_cards').run();
    db.prepare('DELETE FROM menu_items').run();
  });

  describe('POST /api/orders', () => {
    it('should successfully create an order', async () => {
      const item = menuService.createMenuItem({
        name: 'Burger',
        category: 'sandwiches',
        base_price: 8.0,
      });

      // need a valid supplement id. the db is populated with some supplements? Let's just create one if we can or use ID 1 assuming seed.
      // wait, we can just insert a supplement.
      db.prepare(
        "INSERT INTO supplements (id, name, price, available) VALUES (1, 'Cheese', 1.0, 1) ON CONFLICT DO NOTHING"
      ).run();

      const payload = {
        customer_name: 'George',
        items: [
          { menu_item_id: item.id, quantity: 1, size: 'M', supplements: [1] },
        ],
      };

      const response = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send(payload);

      expect(response.status).toBe(201);
      expect(response.body.customer_name).toBe('George');
      expect(response.body.id).toBeDefined();
      expect(response.body.status).toBe('pending');
    });

    it('should successfully create an order with happy hour discount', async () => {
      const item = menuService.createMenuItem({
        name: 'Coke',
        category: 'cold_drinks',
        base_price: 3.0,
      });

      const payload = {
        customer_name: 'Bob',
        discount_type: 'happy_hour',
        items: [{ menu_item_id: item.id, quantity: 1, size: 'M' }],
      };

      const response = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send(payload);

      expect(response.status).toBe(201);
      expect(response.body.discount_amount).toBeDefined();
    });

    it('should return 400 when missing customer name', async () => {
      const payload = {
        items: [{ menu_item_id: 1, quantity: 1, size: 'M' }],
      };

      const response = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send(payload);

      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/customer name is required/i);
    });

    it('should return 400 when no items provided', async () => {
      const response = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({ customer_name: 'Bob', items: [] });
      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/must contain at least one item/i);
    });

    it('should return 400 when menu item is unavailable', async () => {
      const item = menuService.createMenuItem({
        name: 'Burger',
        category: 'sandwiches',
        base_price: 8.0,
        available: 0,
      });

      const response = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({ customer_name: 'Bob', items: [{ menu_item_id: item.id }] });
      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/is not available/i);
    });
  });

  describe('GET /api/orders', () => {
    it('should fetch all orders with pagination metadata', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      // Seed an order
      await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Helen',
          items: [{ menu_item_id: item.id, quantity: 2 }],
        });

      const response = await request(app)
        .get('/api/orders?status=pending&limit=10&offset=0')
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(response.body.data.length).toBe(1);
      expect(response.body.data[0].customer_name).toBe('Helen');
      expect(response.body.pagination).toEqual({
        limit: 10,
        offset: 0,
        total: 1,
        has_more: false,
      });
    });

    it('should enforce maximum limit', async () => {
      const response = await request(app)
        .get('/api/orders?limit=1000')
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(response.body.pagination.limit).toBe(100); // MAX_LIMIT
    });

    it('should return 400 for invalid limit', async () => {
      const response = await request(app)
        .get('/api/orders?limit=abc')
        .set('Authorization', validAuth);
      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/Invalid limit/i);
    });

    it('should return 400 for invalid offset', async () => {
      const response = await request(app)
        .get('/api/orders?offset=-1')
        .set('Authorization', validAuth);
      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/Invalid offset/i);
    });

    it('should handle has_more correctly', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      // Seed two orders
      await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Order 1',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });
      await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Order 2',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });

      const response = await request(app)
        .get('/api/orders?limit=1')
        .set('Authorization', validAuth);

      expect(response.status).toBe(200);
      expect(response.body.data.length).toBe(1);
      expect(response.body.pagination.total).toBe(2);
      expect(response.body.pagination.has_more).toBe(true);
    });
  });

  describe('GET /api/orders/:id', () => {
    it('should return 404 for non-existent order', async () => {
      const response = await request(app)
        .get('/api/orders/999')
        .set('Authorization', validAuth);
      expect(response.status).toBe(404);
    });

    it('should return a single order', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      const createRes = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'John',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });

      const response = await request(app)
        .get(`/api/orders/${createRes.body.id}`)
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(response.body.customer_name).toBe('John');
    });
  });

  describe('PATCH /api/orders/:id/status', () => {
    it('should update order status', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      const createRes = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Jane',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });

      const response = await request(app)
        .patch(`/api/orders/${createRes.body.id}/status`)
        .set('Authorization', validAuth)
        .send({ status: 'ready' });

      expect(response.status).toBe(200);
      expect(response.body.status).toBe('ready');
    });

    it('should return 400 when status is missing', async () => {
      const response = await request(app)
        .patch('/api/orders/1/status')
        .set('Authorization', validAuth)
        .send({});

      expect(response.status).toBe(400);
    });
  });

  describe('POST /api/orders/:id/recalculate', () => {
    it('should recalculate order total', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      const createRes = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Doe',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });

      const response = await request(app)
        .post(`/api/orders/${createRes.body.id}/recalculate`)
        .set('Authorization', validAuth);

      expect(response.status).toBe(200);
      expect(response.body.total).toBeDefined();
    });
  });

  describe('POST /api/orders/:id/cancel', () => {
    it('should cancel an order', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      const createRes = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Jack',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });

      const response = await request(app)
        .post(`/api/orders/${createRes.body.id}/cancel`)
        .set('Authorization', validAuth);

      expect(response.status).toBe(200);
      expect(response.body.status).toBe('cancelled');
    });

    it('should return 400 for non-existent order cancel', async () => {
      const response = await request(app)
        .post('/api/orders/9999/cancel')
        .set('Authorization', validAuth);

      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/Order not found/i);
    });

    it('should return 400 for cancelling delivered order', async () => {
      const item = menuService.createMenuItem({
        name: 'Fries',
        category: 'snacks',
        base_price: 3.0,
      });

      const createRes = await request(app)
        .post('/api/orders')
        .set('Authorization', validAuth)
        .send({
          customer_name: 'Jill',
          items: [{ menu_item_id: item.id, quantity: 1 }],
        });

      await request(app)
        .patch(`/api/orders/${createRes.body.id}/status`)
        .set('Authorization', validAuth)
        .send({ status: 'delivered' });

      const response = await request(app)
        .post(`/api/orders/${createRes.body.id}/cancel`)
        .set('Authorization', validAuth);

      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/Cannot cancel a delivered order/i);
    });
  });
});
