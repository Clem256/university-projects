const request = require('supertest');
const express = require('express');
const db = require('../src/db/database');

// On force un token pour le test
const TEST_TOKEN = 'test_token_123';
process.env.API_TOKEN = TEST_TOKEN;

const { authenticate } = require('../src/middleware/auth');

// Configuration d'une application de test minimale
const app = express();
app.use(express.json());
app.use(authenticate);
app.use('/api/orders', require('../src/routes/orders'));

describe('Verification Manuelle Pagination', () => {
  it('devrait afficher le format de réponse attendu', async () => {
    // On insère quelques données de test en mémoire
    db.prepare(
      "INSERT INTO orders (customer_name, status) VALUES ('Alice', 'pending')"
    ).run();
    db.prepare(
      "INSERT INTO orders (customer_name, status) VALUES ('Bob', 'pending')"
    ).run();

    const res = await request(app)
      .get('/api/orders?limit=1')
      .set('Authorization', 'Bearer ' + TEST_TOKEN);

    console.log('FORMAT DE RÉPONSE OBTENU :');
    console.log(JSON.stringify(res.body, null, 2));

    expect(res.body).toHaveProperty('data');
    expect(res.body).toHaveProperty('pagination');
  });
});
