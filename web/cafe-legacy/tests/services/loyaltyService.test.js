process.env.DB_PATH = ':memory:';

const loyaltyService = require('../../src/services/loyaltyService');
const db = require('../../src/db/database');

describe('Loyalty Service', () => {
  beforeEach(() => {
    db.prepare('DELETE FROM loyalty_cards').run();
  });

  describe('getLoyaltyCard', () => {
    it('should fetch an existing loyalty card by customer name', () => {
      db.prepare(
        'INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
      ).run('Frank', 42);

      const card = loyaltyService.getLoyaltyCard('Frank');
      expect(card).toBeDefined();
      expect(card.points).toBe(42);
    });

    it('should return undefined for a non-existent card', () => {
      const card = loyaltyService.getLoyaltyCard('Ghost');
      expect(card).toBeUndefined();
    });
  });

  describe('getAllLoyaltyCards', () => {
    it('should retrieve all cards in descending order of points', () => {
      db.prepare(
        'INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
      ).run('A', 10);
      db.prepare(
        'INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
      ).run('B', 30);
      db.prepare(
        'INSERT INTO loyalty_cards (customer_name, points) VALUES (?, ?)'
      ).run('C', 20);

      const cards = loyaltyService.getAllLoyaltyCards();
      expect(cards.length).toBe(3);
      expect(cards[0].customer_name).toBe('B');
      expect(cards[1].customer_name).toBe('C');
      expect(cards[2].customer_name).toBe('A');
    });
  });

  describe('estimatePointsForOrder', () => {
    it('should correctly calculate expected points based on items prices and hardcoded rules', () => {
      const items = [
        { price: 5, quantity: 2, category: 'hot_drinks' }, // 10 base, 1.20 tax = 12
      ];

      const points = loyaltyService.estimatePointsForOrder(items);
      expect(points).toBe(12);
    });
  });
});
