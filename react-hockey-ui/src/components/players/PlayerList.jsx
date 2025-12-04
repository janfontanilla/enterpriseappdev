import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import api from '../../api/api';

function PlayerList() {
  const [players, setPlayers] = useState([]);
  const [teams, setTeams] = useState([]);

  useEffect(() => {
    loadPlayers();
    loadTeams();
  }, []);

  const loadPlayers = async () => {
    try {
      const response = await api.get('/players');
      setPlayers(response.data);
    } catch (error) {
      console.error('Error loading players:', error);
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

  const getTeamName = (teamId) => {
    const team = teams.find(t => t.teamId === teamId);
    return team ? team.teamName : '';
  };

  const handleDelete = async (id) => {
    if (window.confirm('Delete player?')) {
      try {
        await api.delete(`/players/${id}`);
        loadPlayers();
      } catch (error) {
        console.error('Error deleting player:', error);
      }
    }
  };

  return (
    <div style={{ fontFamily: 'monospace', margin: '20px' }}>
      <h1>Players</h1>
      <p>
        <Link to="/players/add">Add Player</Link> | <Link to="/teams">Teams</Link>
      </p>
      <table style={{ borderCollapse: 'collapse', width: '100%' }}>
        <thead>
          <tr>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>First Name</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Last Name</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Position</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Jersey</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Age</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Team</th>
            <th style={{ border: '1px solid #000', padding: '8px', textAlign: 'left', backgroundColor: '#f0f0f0' }}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {players.map(player => (
            <tr key={player.playerId}>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{player.firstName}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{player.lastName}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{player.position}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{player.jerseyNumber}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{player.age}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>{getTeamName(player.teamId)}</td>
              <td style={{ border: '1px solid #000', padding: '8px' }}>
                <Link to={`/players/edit/${player.playerId}`}>Edit</Link> | 
                <a href="#" onClick={(e) => { e.preventDefault(); handleDelete(player.playerId); }}>Delete</a>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default PlayerList;

