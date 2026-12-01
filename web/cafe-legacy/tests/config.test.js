const config = require('../src/config');

describe('Config', () => {
  describe('formatDate', () => {
    it('should format date correctly', () => {
      const d = new Date(2023, 4, 15); // May 15, 2023
      expect(config.formatDate(d)).toBe('2023-05-15');
    });

    it('should use current date if none provided', () => {
      const result = config.formatDate();
      expect(result).toMatch(/^\d{4}-\d{2}-\d{2}$/);
    });
  });

  describe('isValidEmail', () => {
    it('should return true for valid email', () => {
      expect(config.isValidEmail('test@example.com')).toBe(true);
    });

    it('should return false for invalid emails', () => {
      expect(config.isValidEmail('invalid')).toBe(false);
      expect(config.isValidEmail('invalid@')).toBe(false);
      expect(config.isValidEmail('@invalid')).toBe(false);
      expect(config.isValidEmail('invalid@domain')).toBe(false);
      expect(config.isValidEmail('invalid@.com')).toBe(false);
      expect(config.isValidEmail('invalid@domain.')).toBe(false);
      expect(config.isValidEmail(null)).toBe(false);
      expect(config.isValidEmail('')).toBe(false);
    });
  });

  describe('generateId', () => {
    it('should generate a 32 char hex string', () => {
      const id = config.generateId();
      expect(id).toMatch(/^[0-9a-f]{32}$/);
    });
  });
});
