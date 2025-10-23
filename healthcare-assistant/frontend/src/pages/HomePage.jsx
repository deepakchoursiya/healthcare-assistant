import { Link } from 'react-router-dom';
import { Activity, Calendar, Shield, Clock } from 'lucide-react';

function HomePage() {
  return (
    <div>
      <div className="card" style={{ textAlign: 'center', marginBottom: '40px' }}>
        <h1 style={{ fontSize: '36px', marginBottom: '16px', color: '#007bff' }}>
          Welcome to Healthcare Assistant
        </h1>
        <p style={{ fontSize: '18px', color: '#666', maxWidth: '600px', margin: '0 auto' }}>
          Your digital health companion for symptom checking and appointment scheduling. 
          Get quick health insights and book appointments with ease.
        </p>
      </div>

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))', gap: '24px' }}>
        <div className="card">
          <div style={{ display: 'flex', alignItems: 'center', marginBottom: '16px' }}>
            <Activity size={32} color="#007bff" style={{ marginRight: '12px' }} />
            <h2 style={{ fontSize: '24px', color: '#333' }}>Symptom Checker</h2>
          </div>
          <p style={{ marginBottom: '20px', color: '#666' }}>
            Describe your symptoms and get AI-powered health insights and recommendations.
          </p>
          <Link to="/symptoms" className="btn btn-primary">
            Check Symptoms
          </Link>
        </div>

        <div className="card">
          <div style={{ display: 'flex', alignItems: 'center', marginBottom: '16px' }}>
            <Calendar size={32} color="#007bff" style={{ marginRight: '12px' }} />
            <h2 style={{ fontSize: '24px', color: '#333' }}>Book Appointment</h2>
          </div>
          <p style={{ marginBottom: '20px', color: '#666' }}>
            Schedule appointments with healthcare professionals at your convenience.
          </p>
          <Link to="/appointments" className="btn btn-primary">
            Book Now
          </Link>
        </div>
      </div>

      <div className="card" style={{ marginTop: '40px' }}>
        <h3 style={{ marginBottom: '20px', color: '#333' }}>Important Disclaimer</h3>
        <div style={{ display: 'flex', alignItems: 'flex-start', gap: '12px' }}>
          <Shield size={24} color="#dc3545" style={{ marginTop: '4px', flexShrink: 0 }} />
          <p style={{ color: '#666', lineHeight: '1.6' }}>
            This application is for informational purposes only and does not provide medical advice. 
            Always consult with qualified healthcare professionals for medical concerns. 
            In case of emergency, contact your local emergency services immediately.
          </p>
        </div>
      </div>

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))', gap: '20px', marginTop: '40px' }}>
        <div className="card" style={{ textAlign: 'center' }}>
          <Clock size={32} color="#28a745" style={{ margin: '0 auto 12px' }} />
          <h4 style={{ marginBottom: '8px' }}>24/7 Available</h4>
          <p style={{ color: '#666', fontSize: '14px' }}>
            Access health insights anytime, anywhere
          </p>
        </div>
        
        <div className="card" style={{ textAlign: 'center' }}>
          <Shield size={32} color="#28a745" style={{ margin: '0 auto 12px' }} />
          <h4 style={{ marginBottom: '8px' }}>Secure & Private</h4>
          <p style={{ color: '#666', fontSize: '14px' }}>
            Your health information is kept confidential
          </p>
        </div>
        
        <div className="card" style={{ textAlign: 'center' }}>
          <Activity size={32} color="#28a745" style={{ margin: '0 auto 12px' }} />
          <h4 style={{ marginBottom: '8px' }}>AI-Powered</h4>
          <p style={{ color: '#666', fontSize: '14px' }}>
            Advanced algorithms for better insights
          </p>
        </div>
      </div>
    </div>
  );
}

export default HomePage;