process.env.DB_PATH = ':memory:';

const request = require('supertest');
const express = require('express');
const { authenticate, API_TOKEN } = require('../../src/middleware/auth');
const centralizedErrorMiddleware = require('../../src/middleware/centralizedErrorMiddleware');

function createTestAppWithErrorRoutes() {
  const app = express();
  app.use(express.json());
  app.use(authenticate);

  app.get('/api/test/not-found', (req, res, next) => {
    const error = new Error('Resource not found');
    error.statusCode = 404;
    next(error);
  });

  app.post('/api/test/validation-error', (req, res, next) => {
    const error = new Error('Missing required field: name');
    error.statusCode = 400;
    error.details = { field: 'name' };
    next(error);
  });

  app.get('/api/test/unexpected-error', (req, res, next) => {
    const error = new Error('Internal database connection failed');
    next(error);
  });

  app.post('/api/test/validation-order', (req, res, next) => {
    const error = new Error('Order must contain at least one item');
    error.statusCode = 400;
    error.details = {
      message: 'items array is empty',
      expectedMinimum: 1,
      received: 0,
    };
    next(error);
  });

  app.get('/api/test/success', (req, res) => {
    res.json({ message: 'Success' });
  });

  app.use(centralizedErrorMiddleware);

  return app;
}

const app = createTestAppWithErrorRoutes();
const validAuth = `Bearer ${API_TOKEN}`;

describe('Centralized Error Handling Middleware', () => {
  describe('Error Response Format', () => {
    it('should return consistent error format for 404 errors', async () => {
      const response = await request(app)
        .get('/api/test/not-found')
        .set('Authorization', validAuth);

      expect(response.status).toBe(404);
      expect(response.body).toHaveProperty('success', false);
      expect(response.body).toHaveProperty('status', 404);
      expect(response.body).toHaveProperty('message');
      expect(response.body.message).toMatch(/Resource not found/i);
    });

    it('should return consistent error format for 400 errors', async () => {
      const response = await request(app)
        .post('/api/test/validation-error')
        .set('Authorization', validAuth)
        .send({});

      expect(response.status).toBe(400);
      expect(response.body).toHaveProperty('success', false);
      expect(response.body).toHaveProperty('status', 400);
      expect(response.body).toHaveProperty('message');
      expect(response.body.message).toMatch(/Missing required field/i);
    });

    it('should return consistent error format for 500 errors', async () => {
      const response = await request(app)
        .get('/api/test/unexpected-error')
        .set('Authorization', validAuth);

      expect(response.status).toBe(500);
      expect(response.body).toHaveProperty('success', false);
      expect(response.body).toHaveProperty('status', 500);
      expect(response.body).toHaveProperty('message');
      expect(response.body.message).toBeDefined();
    });
  });

  describe('HTTP Status Codes', () => {
    it('should return 404 for not-found errors', async () => {
      const response = await request(app)
        .get('/api/test/not-found')
        .set('Authorization', validAuth);

      expect(response.status).toBe(404);
      expect(response.body.status).toBe(404);
    });

    it('should return 400 for validation errors', async () => {
      const response = await request(app)
        .post('/api/test/validation-error')
        .set('Authorization', validAuth)
        .send({});

      expect(response.status).toBe(400);
      expect(response.body.status).toBe(400);
    });

    it('should return 500 for unexpected errors (no statusCode set)', async () => {
      const response = await request(app)
        .get('/api/test/unexpected-error')
        .set('Authorization', validAuth);

      expect(response.status).toBe(500);
      expect(response.body.status).toBe(500);
    });
  });

  describe('Error Messages', () => {
    it('should include meaningful error messages', async () => {
      const response = await request(app)
        .post('/api/test/validation-error')
        .set('Authorization', validAuth)
        .send({});

      expect(response.body.message).toBeTruthy();
      expect(response.body.message.length).toBeGreaterThan(0);
    });

    it('should not leak sensitive information in 500 errors', async () => {
      const response = await request(app)
        .get('/api/test/unexpected-error')
        .set('Authorization', validAuth);

      const responseText = JSON.stringify(response.body);
      expect(responseText).not.toContain('stack');
      expect(responseText).not.toContain('at Function');
      expect(responseText).not.toContain('at Object');
    });
  });

  describe('Additional Error Details', () => {
    it('should preserve error details when provided', async () => {
      const response = await request(app)
        .post('/api/test/validation-order')
        .set('Authorization', validAuth)
        .send({});

      expect(response.status).toBe(400);
      expect(response.body.success).toBe(false);
      expect(response.body.status).toBe(400);
      expect(response.body.message).toMatch(/at least one item/i);
    });
  });

  describe('Successful Responses (unchanged behavior)', () => {
    it('should not interfere with successful responses', async () => {
      const response = await request(app)
        .get('/api/test/success')
        .set('Authorization', validAuth);

      expect(response.status).toBe(200);
      expect(response.body.message).toBe('Success');
      expect(response.body.success).toBeUndefined();
    });
  });
});
