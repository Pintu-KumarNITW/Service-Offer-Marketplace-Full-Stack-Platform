export default function BookingList({ bookings }) {
  return (
    <>
      <h2>Bookings</h2>
      <ul>
        {bookings.map((b) => (
          <li key={b.id}>
            {b.title} for {b.customer}
          </li>
        ))}
      </ul>
    </>
  );
}
