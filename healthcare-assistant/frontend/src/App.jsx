import { BrowserRouter as Router, Routes, Route, Link, useLocation } from 'react-router-dom';
import { Activity, Calendar, Home } from 'lucide-react';
import HomePage from './pages/HomePage';
import SymptomChecker from './pages/SymptomChecker';
import AppointmentScheduler from './pages/AppointmentScheduler';

function Navigation() {
  const location = useLocation();
  
  return (
    <nav className="nav">
      <div className="nav-container">
        <div style={{ display: 'flex', alignItems: 'center', gap: '8px' }}>
          <Activity size={24} color="#007bff" />
          <h1 style={{ color: '#007bff', fontSize: '24px', fontWeight: 'bold' }}>
            Healthcare Assistant
          </h1>
        </div>
        <div className="nav-links">
          <Link 
            to="/" 
            className={`nav-link ${location.pathname === '/' ? 'active' : ''}`}
          >
            <Home size={16} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
            Home
          </Link>
          <Link 
            to="/symptoms" 
            className={`nav-link ${location.pathname === '/symptoms' ? 'active' : ''}`}
          >
            <Activity size={16} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
            Symptom Checker
          </Link>
          <Link 
            to="/appointments" 
            className={`nav-link ${location.pathname === '/appointments' ? 'active' : ''}`}
          >
            <Calendar size={16} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
            Book Appointment
          </Link>
        </div>
      </div>
    </nav>
  );
}

function App() {
  return (
    <Router>
      <div className="App">
        <Navigation />
        <div className="container">
          <Routes>
            <Route path="/" element={<HomePage />} />
            <Route path="/symptoms" element={<SymptomChecker />} />
            <Route path="/appointments" element={<AppointmentScheduler />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;