import { useEffect, useState } from "react";
import API from "../api/client";

export default function Categories() {
  const [categories, setCategories] = useState([]);
  const [name, setName] = useState("");

  const load = async () => {
    const res = await API.get("/categories");
    setCategories(res.data);
  };

  useEffect(() => {
    load();
  }, []);

  const add = async () => {
    if (!name) return;
    await API.post("/categories", { name });
    setName("");
    load();
  };

  const remove = async (id) => {
    await API.delete(`/categories/${id}`);
    load();
  };

  return (
    <div className="card">
      <h3>📁 Categories</h3>

      <input
        value={name}
        onChange={(e) => setName(e.target.value)}
        placeholder="Enter category"
      />
      <button onClick={add}>Add</button>

      <ul>
        {categories.map((c) => (
          <li key={c.id}>
            {c.name}
            <button className="delete" onClick={() => remove(c.id)}>
              Delete
            </button>
          </li>
        ))}
      </ul>
    </div>
  );
}