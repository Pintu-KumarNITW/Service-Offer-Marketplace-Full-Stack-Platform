import { useEffect, useState } from 'react';
import { api } from './services/api';
import AuthForm from './components/AuthForm';
import OfferForm from './components/OfferForm';
import OfferList from './components/OfferList';
import BookingList from './components/BookingList';

export default function App() {
  const [me, setMe] = useState(null); // logged in user
  const [offers, setOffers] = useState([]);
  const [bookings, setBookings] = useState([]);
  const [message, setMessage] = useState(''); // error message

  // run an action and show the error if it fails
  async function run(action) {
    try {
      setMessage('');
      await action();
    } catch (error) {
      setMessage(error.message);
    }
  }

  function load() {
    run(async () => {
      setOffers(await api('/offers'));
      setBookings(me ? await api('/bookings', me.token) : []);
    });
  }

  useEffect(load, [me]);

  const login = (mode, data) => run(async () => setMe(await api('/auth/' + mode, null, data)));
  const addOffer = (data) =>
    run(async () => {
      await api('/offers', me.token, data);
      load();
    });
  const book = (id) =>
    run(async () => {
      await api(`/offers/${id}/book`, me.token, {});
      load();
    });

  return (
    <main>
      <h1>Marketplace</h1>
      <p role="alert">{message}</p>
      {me ? <button onClick={() => setMe(null)}>Sign out</button> : <AuthForm onSubmit={login} />}
      {me?.role === 'PROVIDER' && <OfferForm onSubmit={addOffer} />}
      <OfferList offers={offers} canBook={me?.role === 'USER'} onBook={book} />
      {me && <BookingList bookings={bookings} />}
    </main>
  );
}
