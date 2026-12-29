export default function OfferForm({ onSubmit }) {
  function handle(event) {
    event.preventDefault();
    onSubmit(Object.fromEntries(new FormData(event.target)));
  }
  return (
    <form onSubmit={handle}>
      <input name="title" placeholder="Service title" required />
      <input name="price" type="number" min="1" placeholder="Price" required />
      <button>Post offer</button>
    </form>
  );
}
