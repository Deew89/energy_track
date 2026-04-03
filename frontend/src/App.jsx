import React from 'react';
import { BrowserRouter as Router, Routes, Route, NavLink } from 'react-router-dom';
import { LayoutDashboard, PlusCircle, BarChart3, Clock } from 'lucide-react';
import Dashboard from './pages/Dashboard';
import AddDevice from './pages/AddDevice';
import CostAnalysis from './pages/CostAnalysis';
import AlwaysOn from './pages/AlwaysOn';

function App() {
  return (
    <Router>
      <div className="app-main">
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/add-device" element={<AddDevice />} />
          <Route path="/cost-analysis" element={<CostAnalysis />} />
          <Route path="/247-devices" element={<AlwaysOn />} />
        </Routes>

        {/* Bottom Navigation matching mobile mockup */}
        <nav className="bottom-nav">
          <NavLink to="/" className={({ isActive }) => `nav-item ${isActive ? 'active' : ''}`}>
            <LayoutDashboard size={24} />
            <span>Dashboard</span>
          </NavLink>
          <NavLink to="/add-device" className={({ isActive }) => `nav-item ${isActive ? 'active' : ''}`}>
            <PlusCircle size={24} />
            <span>Add</span>
          </NavLink>
          <NavLink to="/cost-analysis" className={({ isActive }) => `nav-item ${isActive ? 'active' : ''}`}>
            <BarChart3 size={24} />
            <span>Analysis</span>
          </NavLink>
          <NavLink to="/247-devices" className={({ isActive }) => `nav-item ${isActive ? 'active' : ''}`}>
            <Clock size={24} />
            <span>Always-on</span>
          </NavLink>
        </nav>
      </div>
    </Router>
  );
}

export default App;
