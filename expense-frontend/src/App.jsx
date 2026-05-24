import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import Expenses from "./pages/Expenses";
import Categories from "./pages/Categories";
import Summary from "./pages/Summary";
import "./index.css";

export default function App() {
  return (
    <BrowserRouter>
      <div className="app-container">
        <h2>💰 Expense Tracker</h2>

        <nav>
          <Link to="/">Expenses</Link>
          <Link to="/categories">Categories</Link>
          <Link to="/summary">Summary</Link>
        </nav>

        <Routes>
          <Route path="/" element={<Expenses />} />
          <Route path="/categories" element={<Categories />} />
          <Route path="/summary" element={<Summary />} />
        </Routes>
      </div>
    </BrowserRouter>
  );
}