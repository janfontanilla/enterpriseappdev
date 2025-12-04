import React, { useState, useEffect } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import api from '../../api/api';

function EditPlayer() {
  const navigate = useNavigate();
  const { id } = useParams();
  const [teams, setTeams] = useState([]);
  const [player, setPlayer] = useState({
    firstName: '',
    lastName: '',
    position: '',
    jerseyNumber: '',
    age: '',
    teamId: ''
  });

  useEffect(() => {
    loadPlayer();
    loadTeams();
  }, [id]);

  const loadPlayer = async () => {
    try {
      const response = await api.get(`/players/${id}`);
      setPlayer({
        ...response.data,
        jerseyNumber: response.data.jerseyNumber?.toString() || '',
        age: response.data.age?.toString() || ''
      });
    } catch (error) {
      console.error('Error loading player:', error);
    }
  };

  const loadTeams = async () => {
    try {
      const response = await api.get('/teams');
      setTeams(response.data);
    } catch (error) {
      console.error('Error loading teams:', error);
    }
  };

  const handleChange = (e) => {
    setPlayer({
      ...player,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await api.put(`/players/${id}`, {
        ...player,
        jerseyNumber: parseInt(player.jerseyNumber),
        age: parseInt(player.age)
      });
      navigate('/players');
    } catch (error) {
      console.error('Error updating player:', error);
    }
  };

  return (
    <div style={{ fontFamily: 'monospace', margin: '20px' }}>
      <h1>Edit Player</h1>
      <p><a href="/players">Back to Players</a></p>
      <form onSubmit={handleSubmit} style={{ maxWidth: '400px' }}>
        <div style={{ marginTop: '10px' }}>
          <label>First Name:</label>
          <input
            type="text"
            name="firstName"
            value={player.firstName}
            onChange={handleChange}
            required
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Last Name:</label>
          <input
            type="text"
            name="lastName"
            value={player.lastName}
            onChange={handleChange}
            required
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Position:</label>
          <input
            type="text"
            name="position"
            value={player.position}
            onChange={handleChange}
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Jersey Number:</label>
          <input
            type="number"
            name="jerseyNumber"
            value={player.jerseyNumber}
            onChange={handleChange}
            min="0"
            max="99"
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Age:</label>
          <input
            type="number"
            name="age"
            value={player.age}
            onChange={handleChange}
            min="16"
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          />
        </div>
        <div style={{ marginTop: '10px' }}>
          <label>Team:</label>
          <select
            name="teamId"
            value={player.teamId}
            onChange={handleChange}
            required
            style={{ width: '100%', padding: '5px', marginTop: '5px' }}
          >
            <option value="">Select Team</option>
            {teams.map(team => (
              <option key={team.teamId} value={team.teamId}>{team.teamName}</option>
            ))}
          </select>
        </div>
        <button type="submit" style={{ marginTop: '15px', padding: '8px 15px' }}>Update Player</button>
      </form>
    </div>
  );
}

export default EditPlayer;

