// Run completely in memory and avoid mutating production data
process.env.DB_PATH = ':memory:';

const menuService = require('../../src/services/menuService');
const db = require('../../src/db/database');

describe('Menu Service', () => {
  beforeEach(() => {
    // We clean the menu items table before each test
    db.prepare('DELETE FROM menu_items').run();
  });

  afterAll(() => {
    // Optionally close the connection
  });

  describe('createMenuItem', () => {
    it('should create a valid menu item', () => {
      const item = {
        name: 'Espresso',
        category: 'hot_drinks',
        base_price: 2.5,
      };
      const created = menuService.createMenuItem(item);

      expect(created.id).toBeDefined();
      expect(created.name).toBe('Espresso');

      // Verify in DB
      const inDb = menuService.getMenuItem(created.id);
      expect(inDb.name).toBe('Espresso');
    });

    it('should throw an error for invalid category', () => {
      const item = {
        name: 'Weird Item',
        category: 'not_a_category',
        base_price: 10,
      };
      expect(() => menuService.createMenuItem(item)).toThrow(
        'Invalid category: not_a_category'
      );
    });

    it('should throw an error for missing required fields', () => {
      const item = { name: 'Item with no price', category: 'hot_drinks' };
      expect(() => menuService.createMenuItem(item)).toThrow(
        'Name, category and base_price are required'
      );
    });
  });

  describe('getAllMenuItems', () => {
    it('should fetch all available menu items', () => {
      menuService.createMenuItem({
        name: 'Latte',
        category: 'hot_drinks',
        base_price: 3.5,
      });
      menuService.createMenuItem({
        name: 'Croissant',
        category: 'pastries',
        base_price: 2.0,
      });
      menuService.createMenuItem({
        name: 'Hidden Item',
        category: 'snacks',
        base_price: 1.0,
        available: 0,
      }); // not available

      const items = menuService.getAllMenuItems();
      expect(items.length).toBe(2);
      const names = items.map((i) => i.name);
      expect(names).toContain('Latte');
      expect(names).toContain('Croissant');
      expect(names).not.toContain('Hidden Item');
    });

    it('should filter items by category', () => {
      menuService.createMenuItem({
        name: 'Tea',
        category: 'hot_drinks',
        base_price: 2.5,
      });
      menuService.createMenuItem({
        name: 'Muffin',
        category: 'pastries',
        base_price: 3.0,
      });

      const pastries = menuService.getAllMenuItems('pastries');
      expect(pastries.length).toBe(1);
      expect(pastries[0].name).toBe('Muffin');
    });
  });

  describe('deleteMenuItem', () => {
    it('should soft-delete a menu item by setting available = 0', () => {
      const created = menuService.createMenuItem({
        name: 'Soda',
        category: 'cold_drinks',
        base_price: 2.0,
      });

      const result = menuService.deleteMenuItem(created.id);
      expect(result.deleted).toBe(true);

      const inDb = db
        .prepare('SELECT available FROM menu_items WHERE id = ?')
        .get(created.id);
      expect(inDb.available).toBe(0);
    });
  });

  describe('updateMenuItem', () => {
    it('should update specific fields of a menu item', () => {
      const created = menuService.createMenuItem({
        name: 'Old Coffee',
        category: 'hot_drinks',
        base_price: 1.0,
      });

      const updated = menuService.updateMenuItem(created.id, {
        name: 'New Coffee',
        base_price: 1.5,
      });
      expect(updated.name).toBe('New Coffee');
      expect(updated.base_price).toBe(1.5);

      const inDb = menuService.getMenuItem(created.id);
      expect(inDb.name).toBe('New Coffee');
      expect(inDb.base_price).toBe(1.5);
      expect(inDb.category).toBe('hot_drinks'); // should not be changed
    });
  });
});
