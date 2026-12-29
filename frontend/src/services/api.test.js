import { headers } from './api';
test('adds bearer token only when signed in', () => {
  expect(headers('abc').Authorization).toBe('Bearer abc');
  expect(headers(null).Authorization).toBeUndefined();
});
