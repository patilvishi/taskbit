import { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';

function App() {
  const [tasks, setTasks] = useState([]);

  useEffect(() => {
    axios.get('http://localhost:8080/api/tasks/prioritized')
      .then(response => setTasks(response.data))
      .catch(error => console.error('Error fetching tasks:', error));
  }, []);

  return (
    <div className="container mx-auto p-4">
      <h1 className="text-2xl font-bold mb-4">TaskBit</h1>
      <ul className="space-y-2">
        {tasks.map(task => (
          <li key={task.id} className="p-2 bg-gray-100 rounded">
            <h3 className="font-semibold">{task.title}</h3>
            <p>{task.description}</p>
            <p>Due: {task.dueDate}</p>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;