import React, { useState, useEffect } from 'react';

function App() {
  const [description, setDescription] = useState('');
  const [meals, setMeals] = useState([]);
  const [loading, setLoading] = useState(false);

  const fetchMeals = async () => {
    const res = await fetch('/api/meals');
    const data = await res.json();
    setMeals(data);
  };

  const handleAddMeal = async () => {
    if (!description.trim()) return;
    setLoading(true);
    try {
      const res = await fetch(\`/api/meals?description=\${encodeURIComponent(description)}\`, {
        method: 'POST'
      });
      const newMeal = await res.json();
      setMeals(prev => [...prev, newMeal]);
      setDescription('');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchMeals();
  }, []);

  return (
    <div style={{ padding: '2rem', maxWidth: '600px', margin: 'auto' }}>
      <h1>Meal Planner</h1>
      <div style={{ display: 'flex', marginBottom: '1rem' }}>
        <input
          type="text"
          placeholder="Enter meal description..."
          value={description}
          onChange={e => setDescription(e.target.value)}
          style={{ flex: 1, marginRight: '0.5rem' }}
        />
        <button onClick={handleAddMeal} disabled={loading}>
          {loading ? 'Adding...' : 'Add Meal'}
        </button>
      </div>
      <ul>
        {meals.map(meal => (
          <li key={meal.id}>
            <strong>{meal.description}</strong>: {meal.calories} calories
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;