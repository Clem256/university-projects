import { reversePipe } from './nom-pipe';

describe('NomPipe', () => {
  it('create an instance', () => {
    const pipe = new reversePipe();
    expect(pipe).toBeTruthy();
  });
});
