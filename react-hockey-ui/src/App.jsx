import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import TeamList from './components/teams/TeamList';
import AddTeam from './components/teams/AddTeam';
import EditTeam from './components/teams/EditTeam';
import PlayerList from './components/players/PlayerList';
import AddPlayer from './components/players/AddPlayer';
import EditPlayer from './components/players/EditPlayer';

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<TeamList />} />
        <Route path="/teams" element={<TeamList />} />
        <Route path="/teams/add" element={<AddTeam />} />
        <Route path="/teams/edit/:id" element={<EditTeam />} />
        <Route path="/players" element={<PlayerList />} />
        <Route path="/players/add" element={<AddPlayer />} />
        <Route path="/players/edit/:id" element={<EditPlayer />} />
      </Routes>
    </Router>
  );
}

export default App;

