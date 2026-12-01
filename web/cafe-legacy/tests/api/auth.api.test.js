process.env.DB_PATH = ':memory:';

const request = require('supertest');
const express = require('express');
const { authenticate, API_TOKEN } = require('../../src/middleware/auth');
const centralizedErrorMiddleware = require('../../src/middleware/centralizedErrorMiddleware');

// Rebuild the app for testing to avoid importing index.js (which auto-starts server)
function createTestApp() {
  const app = express();
  app.use(express.json());
  app.use(authenticate);
  app.use('/api/menu', require('../../src/routes/menu'));
  app.use('/api/orders', require('../../src/routes/orders'));
  app.use(centralizedErrorMiddleware);
  return app;
}

const app = createTestApp();

describe('API Authentication Vulnerabilities', () => {
  it('should deny access if no token is provided (will fail due to BUG)', async () => {
    // The current auth middleware lets everyone through if no token is provided.
    // This test ASSERTS the correct behavior (expect 401), so it WILL FAIL and
    // highlight the bug for the user performing maintenance.
    const response = await request(app).get('/api/menu');

    // It should be 401 Unauthorized
    expect(response.status).toBe(401);
  });

  it('should deny access if an invalid token is provided (will fail due to BUG)', async () => {
    // Also, if a token is provided but it's wrong, the middleware calls next()
    // without effectively throwing an error, which might result in 200.
    const response = await request(app)
      .get('/api/menu')
      .set('Authorization', 'Bearer WRONG_TOKEN');

    // Should be 401
    expect(response.status).toBe(401);
  });

  it('should succeed with a valid token', async () => {
    // This one actually passes because the token is right, BUT wait,
    // does the API even check `req.authenticated`? We'll assert 200.
    const response = await request(app)
      .get('/api/menu')
      .set('Authorization', 'Bearer ' + API_TOKEN);

    expect(response.status).toBe(200);
  });
});
