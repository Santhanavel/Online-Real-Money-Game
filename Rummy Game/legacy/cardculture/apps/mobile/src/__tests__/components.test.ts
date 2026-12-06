import { CARD_ASPECT_RATIO, COLORS, PLAYER_COORDINATES } from '../theme/tokens';
import { setActiveCategory, setVariants, store } from '../store/store';

describe('CardCulture Mobile Tokens & Store', () => {
  test('matches APK aspect ratio and player coordinates', () => {
    expect(CARD_ASPECT_RATIO).toBeCloseTo(1.42857, 4);
    expect(PLAYER_COORDINATES[5].length).toBe(5);
    expect(COLORS.APP_THEME).toBe('#380000');
  });

  test('Redux store updates lobby state cleanly', () => {
    store.dispatch(setActiveCategory('cash'));
    expect(store.getState().lobby.activeCategory).toBe('cash');
    store.dispatch(setVariants([]));
    expect(store.getState().lobby.variants).toEqual([]);
  });
});
