const db = require('../db/database');

function getLoyaltyCard(customerName) {
  return db
    .prepare('SELECT * FROM loyalty_cards WHERE customer_name = ?')
    .get(customerName);
}

function getAllLoyaltyCards() {
  return db.prepare('SELECT * FROM loyalty_cards ORDER BY points DESC').all();
}

function updateLoyaltyPoints(id, pointsToAddOrModify) {
  return db
    .prepare('UPDATE loyalty_cards SET points = points + ? WHERE id = ?')
    .run(pointsToAddOrModify, id);
}

function updateLoyaltyPointsByName(customerName, pointsToAdd) {
  return db
    .prepare(
      'UPDATE loyalty_cards SET points = points + ? WHERE customer_name = ?'
    )
    .run(pointsToAdd, customerName);
}

function deductLoyaltyPoints(id, pointsToDeduct) {
  return db
    .prepare('UPDATE loyalty_cards SET points = points - ? WHERE id = ?')
    .run(pointsToDeduct, id);
}

function createLoyaltyCard(customerName, points) {
  return db
    .prepare('INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)')
    .run(customerName, points);
}

module.exports = {
  getLoyaltyCard,
  getAllLoyaltyCards,
  updateLoyaltyPoints,
  updateLoyaltyPointsByName,
  deductLoyaltyPoints,
  createLoyaltyCard,
};
