import React, { useState, useEffect } from 'react';
import './App.css';

function App() {
  // State variables to store data and form inputs
  const [colleges, setColleges] = useState([]);
  const [name, setName] = useState('');
  const [location, setLocation] = useState('');
  const [admin, setAdmin] = useState('');

  // 1. Load the list of colleges automatically when the website opens
  useEffect(() => {
    fetchColleges();
  }, []);

  // 2. Function to GET all colleges from your Eclipse Backend
  const fetchColleges = async () => {
    try {
      const response = await fetch('http://localhost:8080/api/colleges/getall');
      const data = await response.json();
      setColleges(data);
    } catch (error) {
      console.error("Backend not running or wrong URL:", error);
    }
  };

  // 3. Function to POST (Save) a new college[cite: 1]
  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await fetch('http://localhost:8080/api/colleges/add', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ 
          collegeName: name, 
          location: location,
          collegeAdmin: admin
        }),
      });
      // Clear the text boxes after clicking register[cite: 1]
      setName('');
      setLocation('');
      setAdmin('');
      fetchColleges(); // Refresh the list to show the new entry[cite: 1]
    } catch (error) {
      console.error("Error saving college:", error);
    }
  };

  // 4. Function to DELETE a college by its ID[cite: 1]
  const deleteCollege = async (id) => {
    if (window.confirm("Are you sure you want to delete this college?")) {
      try {
        await fetch(`http://localhost:8080/api/colleges/delete/${id}`, {
          method: 'DELETE',
        });
        fetchColleges(); // Refresh the list after deleting[cite: 1]
      } catch (error) {
        console.error("Error deleting college:", error);
      }
    }
  };

  return (
    <div className="App">
      <h1>College Management Module</h1>
      
      {/* Registration Form Section */}
      <form onSubmit={handleSubmit} className="college-form">
        <input 
          placeholder="College Name" 
          value={name} 
          onChange={(e) => setName(e.target.value)} 
          required 
        />
        <input 
          placeholder="Location" 
          value={location} 
          onChange={(e) => setLocation(e.target.value)} 
          required 
        />
        <input 
          placeholder="College Admin Name" 
          value={admin} 
          onChange={(e) => setAdmin(e.target.value)} 
          required 
        />
        <button type="submit">Register College</button>
      </form>

      {/* List Display Section */}
      <div className="college-list">
        <h2>Registered Colleges</h2>
        <ul>
          {colleges.map((c) => (
            <li key={c.id}>
              <span>
                <strong>{c.collegeName}</strong> — {c.location} 
                <br />
                <small>Admin: {c.collegeAdmin}</small>
              </span>
              <button 
                className="delete-btn" 
                onClick={() => deleteCollege(c.id)}
              >
                Delete
              </button>
            </li>
          ))}
        </ul>
        {colleges.length === 0 && <p>No colleges found. Register one above!</p>}
      </div>
    </div>
  );
}

export default App;