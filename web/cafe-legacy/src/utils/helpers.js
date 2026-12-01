// Helper utilities for the cafe application

// format a price to 2 decimal places
function formatPrice(price) {
  return parseFloat(price.toFixed(2));
}

// get current timestamp
function now() {
  return new Date().toISOString();
}

module.exports = {
  formatPrice,
  now,
};
