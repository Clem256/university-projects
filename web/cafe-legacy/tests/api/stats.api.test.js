process.env.DB_PATH = ':memory:';

const request = require('supertest');
const express = require('express');
const { authenticate } = require('../../src/middleware/auth');
const centralizedErrorMiddleware = require('../../src/middleware/centralizedErrorMiddleware');

function createTestApp() {
  const app = express();
  app.use(express.json());
  app.use(authenticate);
  app.use('/api/stats', require('../../src/routes/stats'));
  app.use(centralizedErrorMiddleware);
  return app;
}

const app = createTestApp();

describe('Stats API', () => {
  describe('GET /api/stats', () => {
    it('should return stats data with orders', async () => {
      const db = require('../../src/db/database');
      db.prepare(
        "INSERT INTO orders (customer_name, status, total, created_at, updated_at) VALUES ('StatsCustomer', 'completed', 10.5, '2024-05-15 14:30:00', '2024-05-15 14:30:00')"
      ).run();
      const response = await request(app)
        .get('/api/stats?start=2024-01-01&end=2024-12-31')
        .set('Authorization', `Bearer ${process.env.API_TOKEN}`);
      expect(response.status).toBe(200);
      expect(response.body).toBeDefined();
      expect(response.body.revenue).toBeDefined();
    });
  });

  describe('GET /api/stats/loyalty/:customerName', () => {
    it('should return 404 if no loyalty card found', async () => {
      const response = await request(app)
        .get('/api/stats/loyalty/NonExistentCustomer')
        .set('Authorization', `Bearer ${process.env.API_TOKEN}`);
      expect(response.status).toBe(404);
    });

    it('should return loyalty card if found', async () => {
      const db = require('../../src/db/database');
      db.prepare(
        "INSERT INTO loyalty_cards (customer_name, points) VALUES ('TestLoyaltyCustomer', 5)"
      ).run();

      const response = await request(app)
        .get('/api/stats/loyalty/TestLoyaltyCustomer')
        .set('Authorization', `Bearer ${process.env.API_TOKEN}`);

      expect(response.status).toBe(200);
      expect(response.body.customer_name).toBe('TestLoyaltyCustomer');
      expect(response.body.points).toBe(5);
    });
  });

  describe('GET /api/stats/loyalty', () => {
    it('should return all loyalty cards', async () => {
      const response = await request(app)
        .get('/api/stats/loyalty')
        .set('Authorization', `Bearer ${process.env.API_TOKEN}`);
      expect(response.status).toBe(200);
      expect(Array.isArray(response.body)).toBe(true);
    });
  });
});
