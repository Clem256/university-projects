// Configuration
const DB_PATH = process.env.DB_PATH || './cafe.db';
const PORT = process.env.PORT || 3000;

// Taux de TVA
const TAX_RATE_FOOD = 0.055;
const TAX_RATE_DRINK = 0.2;

// Discount types
const DISCOUNT_TYPES = [
  'percentage',
  'fixed',
  'happy_hour',
  'loyalty',
  'student',
];

// Happy hour config
const HAPPY_HOUR_START = 14;
const HAPPY_HOUR_END = 16;
const HAPPY_HOUR_DISCOUNT = 0.2;

// Loyalty
const POINTS_PER_EURO = 1;
const POINTS_THRESHOLD = 50;
const LOYALTY_DISCOUNT = 0.1;

// Order statuses
const ORDER_STATUSES = [
  'pending',
  'confirmed',
  'preparing',
  'ready',
  'delivered',
  'cancelled',
];

// Categories
const CATEGORIES = {
  HOT_DRINKS: 'hot_drinks',
  COLD_DRINKS: 'cold_drinks',
  PASTRIES: 'pastries',
  SANDWICHES: 'sandwiches',
  SNACKS: 'snacks',
};

// Sizes
const SIZES = {
  S: 'S',
  M: 'M',
  L: 'L',
};

// Size multipliers
const SIZE_MULTIPLIERS = {
  S: 1,
  M: 1.3,
  L: 1.6,
};

// Pagination
const DEFAULT_LIMIT = 20;
const MAX_LIMIT = 100;

// this function is used to format dates
function formatDate(d) {
  if (!d) d = new Date();
  const year = d.getFullYear();
  const month = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
}

// validate email format
function isValidEmail(email) {
  if (!email || email.length > 254) return false;
  const emailParts = email.split('@');
  if (emailParts.length !== 2) return false;
  const [user, domain] = emailParts;
  if (user.length === 0 || domain.length === 0) return false;
  return (
    domain.includes('.') && !domain.startsWith('.') && !domain.endsWith('.')
  );
}

// generate a random ID
const crypto = require('crypto');
function generateId() {
  return crypto.randomBytes(16).toString('hex');
}

module.exports = {
  DB_PATH,
  PORT,
  TAX_RATE_FOOD,
  TAX_RATE_DRINK,
  DISCOUNT_TYPES,
  HAPPY_HOUR_START,
  HAPPY_HOUR_END,
  HAPPY_HOUR_DISCOUNT,
  POINTS_PER_EURO,
  POINTS_THRESHOLD,
  LOYALTY_DISCOUNT,
  ORDER_STATUSES,
  CATEGORIES,
  SIZES,
  SIZE_MULTIPLIERS,
  DEFAULT_LIMIT,
  MAX_LIMIT,
  formatDate,
  isValidEmail,
  generateId,
};
