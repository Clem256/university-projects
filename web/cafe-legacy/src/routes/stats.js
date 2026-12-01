const express = require('express');
const router = express.Router();
const orderService = require('../services/orderService');
const {
  getLoyaltyCard,
  getAllLoyaltyCards,
} = require('../services/loyaltyService');

// get stats
router.get('/', (req, res, next) => {
  try {
    let startDate = req.query.start;
    let endDate = req.query.end;
    let stats = orderService.getStats(startDate, endDate);
    res.json(stats);
  } catch (e) {
    next(e);
  }
});

// loyalty card info
router.get('/loyalty/:customerName', (req, res, next) => {
  try {
    let card = getLoyaltyCard(req.params.customerName);
    if (!card) {
      const error = new Error('No loyalty card found');
      error.statusCode = 404;
      return next(error);
    }
    res.json(card);
  } catch (e) {
    next(e);
  }
});

// all loyalty cards
router.get('/loyalty', (req, res, next) => {
  try {
    res.json(getAllLoyaltyCards());
  } catch (e) {
    next(e);
  }
});

module.exports = router;
