import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import api from '../../api/api';

function TeamList() {
  const [teams, setTeams] = useState([]);

  useEffect(() => {
    loadTeams();
  }, []);

  const loadTeams = async () => {
    try {
      const response = await api.get('/teams');
      setTeams(response.data);
    } catch (error) {
      console.error('Error loading teams:', error);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Delete team?')) {
      try {
        await api.delete(`/teams/${id}`);
        loadTeams();
      } catch (error) {
        console.error('Error deleting team:', error);
      }
    }
  };

  return (
    <div style={{ fontFamily: 'monospace', margin: '20px' }}>
      <h1>Teams</h1>
      <p>
        <Link to="/teams/add">Add Team</Link> | <Link to="/players">Players</Link>
      </p>
      <table style={{ borderCollapse: 'collapse', width: '100%' }}>
        <thead>
          <tr>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Team Name</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>City</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Founded</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Coach</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {teams.map(team => (
            <tr key={team.teamId}>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{team.teamName}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{team.city}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{team.founded}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{team.coachName}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>
                <Link to={`/teams/edit/${team.teamId}`}>Edit</Link> | 
                <a href="#" onClick={(e) => { e.preventDefault(); handleDelete(team.teamId); }}>Delete</a>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default TeamList;

