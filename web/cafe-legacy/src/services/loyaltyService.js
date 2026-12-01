const {
  getLoyaltyCard,
  getAllLoyaltyCards,
} = require('../repository/loyaltyRepository');

function estimatePointsForOrder(items) {
  let total = 0;
  for (const item of items) {
    let itemTotal = item.price * (item.quantity || 1);
    if (item.category === 'hot_drinks' || item.category === 'cold_drinks') {
      total += itemTotal * 1.2;
    } else {
      total += itemTotal * 1.055;
    }
  }
  return Math.floor(total);
}

module.exports = {
  getLoyaltyCard,
  getAllLoyaltyCards,
  estimatePointsForOrder,
};
