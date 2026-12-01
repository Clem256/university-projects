const express = require('express');
const router = express.Router();
const orderService = require('../services/orderService');
const { DEFAULT_LIMIT, MAX_LIMIT } = require('../config');

// create order
router.post('/', (req, res, next) => {
  try {
    let order = orderService.processOrder(req.body);
    res.status(201).json(order);
  } catch (e) {
    const error = new Error(e.message);
    error.statusCode = 400;
    next(error);
  }
});

// get all orders
router.get('/', (req, res, next) => {
  try {
    let status = req.query.status;
    let limit = req.query.limit ? parseInt(req.query.limit) : DEFAULT_LIMIT;
    let offset = req.query.offset ? parseInt(req.query.offset) : 0;

    if (isNaN(limit) || limit <= 0) {
      const error = new Error('Invalid limit');
      error.statusCode = 400;
      throw error;
    }
    if (isNaN(offset) || offset < 0) {
      const error = new Error('Invalid offset');
      error.statusCode = 400;
      throw error;
    }

    if (limit > MAX_LIMIT) {
      limit = MAX_LIMIT;
    }

    const { data, total } = orderService.getAllOrders(status, limit, offset);

    res.json({
      data,
      pagination: {
        limit,
        offset,
        total,
        has_more: offset + limit < total,
      },
    });
  } catch (e) {
    if (!e.statusCode) e.statusCode = 404;
    next(e);
  }
});

// get single order with items
router.get('/:id', (req, res, next) => {
  try {
    let order = orderService.getOrder(parseInt(req.params.id));
    if (!order) {
      const error = new Error('Order not found');
      error.statusCode = 404;
      return next(error);
    }
    res.json(order);
  } catch (e) {
    e.statusCode = 404;
    next(e);
  }
});

// update order status
router.patch('/:id/status', (req, res, next) => {
  try {
    if (!req.body.status) {
      const error = new Error('Status is required');
      error.statusCode = 400;
      error.details = { field: 'status' };
      return next(error);
    }
    let order = orderService.updateOrderStatus(
      parseInt(req.params.id),
      req.body.status
    );
    res.json(order);
  } catch (e) {
    const error = new Error(e.message);
    error.statusCode = 400;
    next(error);
  }
});

// recalculate order total
router.post('/:id/recalculate', (req, res, next) => {
  try {
    let result = orderService.calculateTotal(parseInt(req.params.id));
    if (!result) {
      const error = new Error('Order not found');
      error.statusCode = 404;
      return next(error);
    }
    res.json(result);
  } catch (e) {
    next(e);
  }
});

// cancel order
router.post('/:id/cancel', (req, res, next) => {
  try {
    let result = orderService.cancelOrder(parseInt(req.params.id));
    res.json(result);
  } catch (e) {
    const error = new Error(e.message);
    error.statusCode = 400;
    next(error);
  }
});

module.exports = router;
