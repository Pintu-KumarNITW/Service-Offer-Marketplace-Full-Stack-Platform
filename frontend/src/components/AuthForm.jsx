import { useRef } from 'react';

export default function AuthForm({ onSubmit }) {
  const mode = useRef('login'); // which button was clicked
  function handle(event) {
    event.preventDefault();
    const data = Object.fromEntries(new FormData(event.target));
    onSubmit(mode.current, data);
  }
  return (
    <form onSubmit={handle}>
      <input name="username" placeholder="Username" required />
      <input name="password" type="password" placeholder="Password (8+)" required />
      <select name="role">
        <option>USER</option>
        <option>PROVIDER</option>
      </select>
      <button onClick={() => (mode.current = 'login')}>Sign in</button>
      <button onClick={() => (mode.current = 'register')}>Register</button>
    </form>
  );
}
