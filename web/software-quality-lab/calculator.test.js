const calculator = require('./calculator')
//liste des 2 test unitaire , activable via npm test
test('Somme avec 1 seul chiffre, le résultat devrait être lui-même', () => {
    expect(calculator.add('1')).toBe(1);
});
test('Somme avec 2 chiffres, le résultat devrait être la somme', () => {
    expect(calculator.add('3,3')).toBe(6);
});