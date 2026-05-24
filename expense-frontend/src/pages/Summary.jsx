import { useState } from "react";
import API from "../api/client";
import {
  PieChart,
  Pie,
  Cell,
  Tooltip,
  Legend,
  ResponsiveContainer,
} from "recharts";

export default function Summary() {
  const [month, setMonth] = useState("");
  const [data, setData] = useState(null);

  const load = async () => {
    const res = await API.get(`/expenses/summary?month=${month}`);
    setData(res.data);
  };

  const chartData =
    data?.byCategory?.map((item) => ({
      name: item.categoryName,
      value: item.total,
    })) || [];

  const COLORS = ["#6366f1", "#10b981", "#f59e0b", "#ef4444", "#3b82f6"];

  return (
    <div style={{ padding: "20px" }}>
      <h3>📊 Monthly Summary</h3>

      <input
        type="month"
        value={month}
        onChange={(e) => setMonth(e.target.value)}
      />

      <button onClick={load}>Get Summary</button>

      {data && (
        <div style={{ marginTop: "20px" }}>
          <h4>Total Spending: ₹{data.total}</h4>

          {/* PIE CHART */}
          <div style={{ width: "100%", height: 350 }}>
            <ResponsiveContainer>
              <PieChart>
                <Pie
                  data={chartData}
                  dataKey="value"
                  nameKey="name"
                  cx="50%"
                  cy="50%"
                  outerRadius={120}
                  label
                >
                  {chartData.map((entry, index) => (
                    <Cell
                      key={`cell-${index}`}
                      fill={COLORS[index % COLORS.length]}
                    />
                  ))}
                </Pie>

                <Tooltip />
                <Legend />
              </PieChart>
            </ResponsiveContainer>
          </div>

          {/* TABLE BELOW CHART */}
          <div style={{ marginTop: "20px" }}>
            <h4>Breakdown</h4>
            <ul>
              {data.byCategory.map((c) => (
                <li key={c.categoryId}>
                  {c.categoryName} : ₹{c.total}
                </li>
              ))}
            </ul>
          </div>
        </div>
      )}
    </div>
  );
}