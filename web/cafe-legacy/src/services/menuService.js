const { SIZE_MULTIPLIERS } = require('../config');
const { formatPrice } = require('../utils/helpers');
const {
  getAllMenuItems,
  getMenuItem,
  createMenuItem,
  updateMenuItem,
  deleteMenuItem,
  getSupplements,
  getSupplement,
} = require('../repository/menuRepository');

function getMenuWithPrices() {
  let items = getAllMenuItems();
  return items.map((item) => {
    let prices = {};
    for (let size in SIZE_MULTIPLIERS) {
      prices[size] = formatPrice(item.base_price * SIZE_MULTIPLIERS[size]);
    }
    return { ...item, prices };
  });
}

module.exports = {
  getAllMenuItems,
  getMenuItem,
  createMenuItem,
  updateMenuItem,
  deleteMenuItem,
  getMenuWithPrices,
  getSupplements,
  getSupplement,
};
