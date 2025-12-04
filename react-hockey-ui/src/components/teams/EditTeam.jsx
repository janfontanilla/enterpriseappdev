import React, { useState, useEffect } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import api from '../../api/api';

function EditTeam() {
  const navigate = useNavigate();
  const { id } = useParams();
  const [team, setTeam] = useState({
    teamName: '',
    city: '',
    founded: '',
    coachName: ''
  });

  useEffect(() => {
    loadTeam();
  }, [id]);

  const loadTeam = async () => {
    try {
      const response = await api.get(`/teams/${id}`);
      setTeam(response.data);
    } catch (error) {
      console.error('Error loading team:', error);
    }
  };

  const handleChange = (e) => {
    setTeam({
      ...team,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await api.put(`/teams/${id}`, team);
      navigate('/teams');
    } catch (error) {
      console.error('Error updating team:', error);
    }
  };

  return (
    <div style={{ fontFamily: 'monospace', margin: '20px' }}>
      <h1>Edit Team</h1>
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
        <button type="submit" style={{ marginTop: '15px', padding: '8px 15px' }}>Update Team</button>
      </form>
    </div>
  );
}

export default EditTeam;

