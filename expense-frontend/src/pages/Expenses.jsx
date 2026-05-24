import { useEffect, useState } from "react";
import API from "../api/client";

export default function Expenses() {
  const [expenses, setExpenses] = useState([]);
  const [categories, setCategories] = useState([]);

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const [form, setForm] = useState({
    description: "",
    amount: "",
    date: "",
    categoryId: "",
  });

  const loadExpenses = async () => {
    try {
      setLoading(true);
      setError(null);

      const res = await API.get("/expenses");
      setExpenses(res.data);

    } catch (err) {
      setError("Failed to load expenses. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  const loadCategories = async () => {
    try {
      const res = await API.get("/categories");
      setCategories(res.data);
    } catch (err) {
      console.log("Failed to load categories");
    }
  };

  useEffect(() => {
    loadExpenses();
    loadCategories();
  }, []);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const addExpense = async () => {
    await API.post("/expenses", {
      ...form,
      amount: parseFloat(form.amount),
      categoryId: parseInt(form.categoryId),
    });

    setForm({
      description: "",
      amount: "",
      date: "",
      categoryId: "",
    });

    loadExpenses();
  };

  const remove = async (id) => {
    await API.delete(`/expenses/${id}`);
    loadExpenses();
  };

  if (loading) {
    return (
      <div className="card">
        <h3>Loading expenses... ⏳</h3>
      </div>
    );
  }

  if (error) {
    return (
      <div className="card">
        <h3 style={{ color: "red" }}>{error}</h3>
        <button onClick={loadExpenses}>Retry</button>
      </div>
    );
  }

  return (
    <div>
      <h3>Expenses</h3>

      {}
      <input
        name="description"
        placeholder="Description"
        value={form.description}
        onChange={handleChange}
      />

      <input
        name="amount"
        placeholder="Amount"
        value={form.amount}
        onChange={handleChange}
      />

      <input
        name="date"
        type="date"
        value={form.date}
        onChange={handleChange}
      />

      <select
        name="categoryId"
        value={form.categoryId}
        onChange={handleChange}
      >
        <option value="">Select Category</option>
        {categories.map((c) => (
          <option key={c.id} value={c.id}>
            {c.name}
          </option>
        ))}
      </select>

      <button onClick={addExpense}>Add Expense</button>

      {}
      {expenses.length === 0 ? (
        <div className="card">
          <h3>No expenses found 📭</h3>
        </div>
      ) : (
        <ul>
          {expenses.map((e) => (
            <li key={e.id}>
              {e.description} - ₹{e.amount} - {e.categoryName}
              <button onClick={() => remove(e.id)}>Delete</button>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}