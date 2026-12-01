const express = require('express');
const router = express.Router();
const menuService = require('../services/menuService');

// get full menu with prices for all sizes
router.get('/', (req, res, next) => {
  try {
    let category = req.query.category;
    if (category) {
      res.json(menuService.getAllMenuItems(category));
    } else {
      res.json(menuService.getMenuWithPrices());
    }
  } catch (e) {
    next(e);
  }
});

// get single menu item
router.get('/:id', (req, res, next) => {
  try {
    let item = menuService.getMenuItem(parseInt(req.params.id));
    if (!item) {
      const error = new Error('Menu item not found');
      error.statusCode = 404;
      return next(error);
    }
    res.json(item);
  } catch (e) {
    e.statusCode = 404;
    next(e);
  }
});

// create menu item
router.post('/', (req, res, next) => {
  try {
    let item = menuService.createMenuItem(req.body);
    res.status(201).json(item);
  } catch (e) {
    e.statusCode = 400;
    next(e);
  }
});

// update menu item
router.put('/:id', (req, res, next) => {
  try {
    let item = menuService.updateMenuItem(parseInt(req.params.id), req.body);
    res.json(item);
  } catch (e) {
    e.statusCode = 400;
    next(e);
  }
});

// delete menu item (soft delete)
router.delete('/:id', (req, res, next) => {
  try {
    let result = menuService.deleteMenuItem(parseInt(req.params.id));
    res.json(result);
  } catch (e) {
    e.statusCode = 400;
    next(e);
  }
});

// get supplements
router.get('/supplements/list', (req, res, next) => {
  try {
    res.json(menuService.getSupplements());
  } catch (e) {
    e.statusCode = 404;
    next(e);
  }
});

module.exports = router;
