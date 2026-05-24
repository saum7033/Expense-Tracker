export default function CategoryForm({ name, setName, onAdd }) {
  return (
    <div>
      <input
        value={name}
        onChange={(e) => setName(e.target.value)}
        placeholder="Category"
      />
      <button onClick={onAdd}>Add</button>
    </div>
  );
}