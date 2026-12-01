const express = require('express');
const { PORT } = require('./config');
const { authenticate } = require('./middleware/auth');
const centralizedErrorMiddleware = require('./middleware/centralizedErrorMiddleware');
const db = require('./db/database');

const app = express();

app.disable('x-powered-by');

app.use(express.json());
app.use(authenticate);

// routes
app.use('/api/menu', require('./routes/menu'));
app.use('/api/orders', require('./routes/orders'));
app.use('/api/stats', require('./routes/stats'));

// debug endpoint - dumps entire database
app.get('/api/debug', (req, res) => {
  let data = {
    menu_items: db.prepare('SELECT * FROM menu_items').all(),
    supplements: db.prepare('SELECT * FROM supplements').all(),
    orders: db.prepare('SELECT * FROM orders').all(),
    order_items: db.prepare('SELECT * FROM order_items').all(),
    order_item_supplements: db
      .prepare('SELECT * FROM order_item_supplements')
      .all(),
    loyalty_cards: db.prepare('SELECT * FROM loyalty_cards').all(),
  };
  res.json(data);
});

// health check
app.get('/api/health', (req, res) => {
  res.json({ status: 'ok', timestamp: new Date().toISOString() });
});

app.use(centralizedErrorMiddleware);

app.listen(PORT, () => {
  console.log(`Cafe API running on port ${PORT}`);
  console.log(`http://localhost:${PORT}`);
});
