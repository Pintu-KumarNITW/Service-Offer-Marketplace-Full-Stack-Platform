/** @jest-environment jsdom */
import { render, screen, fireEvent } from '@testing-library/react';
import App from './App';

const reply = (data) => ({ ok: true, status: 200, json: async () => data });

test('user signs in and books an offer', async () => {
  const offer = { id: 1, title: 'Plumbing', price: 500, provider: 'ravi' };
  let booked = false;
  global.fetch = jest.fn(async (url) => {
    if (url === '/api/auth/login') return reply({ token: 't', role: 'USER' });
    if (url === '/api/offers/1/book') {
      booked = true;
      return reply({});
    }
    if (url === '/api/bookings')
      return reply(booked ? [{ id: 9, title: 'Plumbing', customer: 'asha' }] : []);
    return reply([offer]);
  });
  render(<App />);
  fireEvent.change(screen.getByPlaceholderText('Username'), { target: { value: 'asha' } });
  fireEvent.change(screen.getByPlaceholderText('Password (8+)'), {
    target: { value: 'password1' },
  });
  fireEvent.click(screen.getByText('Sign in'));
  fireEvent.click(await screen.findByText('Book'));
  expect(await screen.findByText('Plumbing for asha')).toBeTruthy();
});
