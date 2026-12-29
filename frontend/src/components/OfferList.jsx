export default function OfferList({ offers, canBook, onBook }) {
  return (
    <>
      <h2>Offers</h2>
      <ul>
        {offers.map((offer) => (
          <li key={offer.id}>
            {offer.title}, ₹{offer.price} by {offer.provider}
            {canBook && <button onClick={() => onBook(offer.id)}>Book</button>}
          </li>
        ))}
      </ul>
    </>
  );
}
