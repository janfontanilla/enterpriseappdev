import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../../api/api';

function AddTeam() {
  const navigate = useNavigate();
  const [team, setTeam] = useState({
    teamName: '',
    city: '',
    founded: '',
    coachName: ''
  });

  const handleChange = (e) => {
    setTeam({
      ...team,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await api.post('/teams', team);
      navigate('/teams');
    } catch (error) {
      console.error('Error creating team:', error);
    }
  };

  return (
    <div style={{ fontFamily: 'monospace', margin: '20px' }}>
      <h1>Add Team</h1>
      <p><a href="/teams">Back to Teams</a></p>
      <form onSubmit={handleSubmit} style={{ maxWidth: '400px' }}>
        <div style={{ marginTop: '10px' }}>
          <label>Team Name:</label>
          <input
            type="text"
            name="teamName"
            value={team.teamName}
            onChange={handleChange}
            required
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>City:</label>
          <input
            type="text"
            name="city"
            value={team.city}
            onChange={handleChange}
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Founded:</label>
          <input
            type="number"
            name="founded"
            value={team.founded}
            onChange={handleChange}
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Coach Name:</label>
          <input
            type="text"
            name="coachName"
            value={team.coachName}
            onChange={handleChange}
            required
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <button type="submit" style={{ marginTop: '15px', padding: '8px 15px' }}>Add Team</button>
      </form>
    </div>
  );
}

export default AddTeam;

