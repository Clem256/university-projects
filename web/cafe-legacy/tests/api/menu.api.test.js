process.env.DB_PATH = ':memory:';

const request = require('supertest');
const express = require('express');
const { authenticate, API_TOKEN } = require('../../src/middleware/auth');
const centralizedErrorMiddleware = require('../../src/middleware/centralizedErrorMiddleware');
const db = require('../../src/db/database');

function createTestApp() {
  const app = express();
  app.use(express.json());
  app.use(authenticate);
  app.use('/api/menu', require('../../src/routes/menu'));
  app.use(centralizedErrorMiddleware);
  return app;
}

const app = createTestApp();
const validAuth = `Bearer ${API_TOKEN}`;

describe('Menu API', () => {
  beforeEach(() => {
    db.prepare('DELETE FROM menu_items').run();
  });

  describe('GET /api/menu', () => {
    it('should return empty list when no menu items exist', async () => {
      const response = await request(app)
        .get('/api/menu')
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(response.body).toEqual([]);
    });

    it('should return menu items with calculated prices', async () => {
      // Seed data
      db.prepare(
        "INSERT INTO menu_items (name, category, base_price, available) VALUES ('Tea', 'hot_drinks', 2.00, 1)"
      ).run();

      const response = await request(app)
        .get('/api/menu')
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(response.body.length).toBe(1);
      expect(response.body[0].name).toBe('Tea');
      expect(response.body[0].prices).toBeDefined(); // expects getMenuWithPrices
    });
  });

  describe('GET /api/menu/:id', () => {
    it('should return 404 for non-existent item', async () => {
      const response = await request(app)
        .get('/api/menu/999')
        .set('Authorization', validAuth);
      expect(response.status).toBe(404);
    });

    it('should return a single menu item', async () => {
      db.prepare(
        "INSERT INTO menu_items (name, category, base_price, available) VALUES ('Tea', 'hot_drinks', 2.00, 1)"
      ).run();
      const row = db
        .prepare("SELECT id FROM menu_items WHERE name = 'Tea'")
        .get();

      const response = await request(app)
        .get(`/api/menu/${row.id}`)
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(response.body.name).toBe('Tea');
    });
  });

  describe('POST /api/menu', () => {
    it('should create a new menu item', async () => {
      const payload = {
        name: 'Cookie',
        category: 'pastries',
        base_price: 1.5,
      };

      const response = await request(app)
        .post('/api/menu')
        .set('Authorization', validAuth)
        .send(payload);

      expect(response.status).toBe(201);
      expect(response.body.id).toBeDefined();
      expect(response.body.name).toBe('Cookie');
    });

    it('should return 400 for invalid data', async () => {
      const payload = { name: 'Nameless' }; // missing category & price

      const response = await request(app)
        .post('/api/menu')
        .set('Authorization', validAuth)
        .send(payload);

      expect(response.status).toBe(400);
      expect(response.body.error).toMatch(/required/i);
    });
  });

  describe('PUT /api/menu/:id', () => {
    it('should update a menu item', async () => {
      db.prepare(
        "INSERT INTO menu_items (name, category, base_price, available) VALUES ('Tea', 'hot_drinks', 2.00, 1)"
      ).run();
      const row = db
        .prepare("SELECT id FROM menu_items WHERE name = 'Tea'")
        .get();

      const response = await request(app)
        .put(`/api/menu/${row.id}`)
        .set('Authorization', validAuth)
        .send({
          name: 'Green Tea',
          base_price: 2.5,
          category: 'cold_drinks',
          available: 0,
        });

      expect(response.status).toBe(200);
      expect(response.body.name).toBe('Green Tea');
      expect(response.body.base_price).toBe(2.5);
      expect(response.body.category).toBe('cold_drinks');
      expect(response.body.available).toBe(0);
    });
  });

  describe('DELETE /api/menu/:id', () => {
    it('should soft delete a menu item', async () => {
      db.prepare(
        "INSERT INTO menu_items (name, category, base_price, available) VALUES ('Tea', 'hot_drinks', 2.00, 1)"
      ).run();
      const row = db
        .prepare("SELECT id FROM menu_items WHERE name = 'Tea'")
        .get();

      const response = await request(app)
        .delete(`/api/menu/${row.id}`)
        .set('Authorization', validAuth);

      expect(response.status).toBe(200);
      expect(response.body.deleted).toBe(true);
    });
  });

  describe('GET /api/menu/supplements/list', () => {
    it('should return list of supplements', async () => {
      const response = await request(app)
        .get('/api/menu/supplements/list')
        .set('Authorization', validAuth);
      expect(response.status).toBe(200);
      expect(Array.isArray(response.body)).toBe(true);
    });
  });
});
