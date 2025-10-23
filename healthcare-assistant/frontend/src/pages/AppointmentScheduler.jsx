import { useState, useEffect } from 'react';
import { appointmentService } from '../services/api';
import { Calendar, Clock, User, CheckCircle, AlertCircle } from 'lucide-react';

function AppointmentScheduler() {
  const [availableSlots, setAvailableSlots] = useState([]);
  const [selectedSlot, setSelectedSlot] = useState(null);
  const [formData, setFormData] = useState({
    patientName: '',
    age: '',
    email: '',
    phone: '',
    reason: '',
    doctorPreference: ''
  });
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchAvailableSlots();
  }, []);

  const fetchAvailableSlots = async () => {
    try {
      const slots = await appointmentService.getAvailableSlots();
      setAvailableSlots(slots);
    } catch (err) {
      setError('Failed to load available slots');
    }
  };

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSlotSelect = (slot) => {
    setSelectedSlot(slot);
    setFormData({
      ...formData,
      doctorPreference: slot.doctorName
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!selectedSlot) {
      setError('Please select an appointment slot');
      return;
    }

    setLoading(true);
    setError('');
    setResult(null);

    try {
      const requestData = {
        ...formData,
        age: parseInt(formData.age),
        appointmentDateTime: selectedSlot.dateTime
      };

      const response = await appointmentService.bookAppointment(requestData);
      setResult(response);
      setFormData({
        patientName: '',
        age: '',
        email: '',
        phone: '',
        reason: '',
        doctorPreference: ''
      });
      setSelectedSlot(null);
    } catch (err) {
      setError('Failed to book appointment. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const formatDateTime = (dateTime) => {
    const date = new Date(dateTime);
    return date.toLocaleString('en-US', {
      weekday: 'long',
      year: 'numeric',
      month: 'long',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  return (
    <div>
      <div className="card">
        <h2 style={{ marginBottom: '24px', color: '#333' }}>Book an Appointment</h2>
        
        <div style={{ marginBottom: '32px' }}>
          <h3 style={{ marginBottom: '16px', color: '#333' }}>Available Slots</h3>
          {availableSlots.length === 0 ? (
            <p style={{ color: '#666' }}>Loading available slots...</p>
          ) : (
            <div style={{ display: 'grid', gap: '12px' }}>
              {availableSlots.map((slot, index) => (
                <div
                  key={index}
                  onClick={() => handleSlotSelect(slot)}
                  style={{
                    padding: '16px',
                    border: selectedSlot === slot ? '2px solid #007bff' : '1px solid #ddd',
                    borderRadius: '8px',
                    cursor: 'pointer',
                    backgroundColor: selectedSlot === slot ? '#f8f9ff' : 'white',
                    transition: 'all 0.2s'
                  }}
                >
                  <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                    <div>
                      <div style={{ display: 'flex', alignItems: 'center', gap: '8px', marginBottom: '4px' }}>
                        <Calendar size={16} color="#007bff" />
                        <span style={{ fontWeight: '500' }}>{formatDateTime(slot.dateTime)}</span>
                      </div>
                      <div style={{ display: 'flex', alignItems: 'center', gap: '8px' }}>
                        <User size={16} color="#666" />
                        <span style={{ color: '#666' }}>{slot.doctorName} - {slot.specialty}</span>
                      </div>
                    </div>
                    {selectedSlot === slot && (
                      <CheckCircle size={20} color="#007bff" />
                    )}
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>

        <form onSubmit={handleSubmit}>
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '16px' }}>
            <div className="form-group">
              <label className="form-label">Patient Name *</label>
              <input
                type="text"
                name="patientName"
                value={formData.patientName}
                onChange={handleInputChange}
                className="form-input"
                required
              />
            </div>

            <div className="form-group">
              <label className="form-label">Age *</label>
              <input
                type="number"
                name="age"
                value={formData.age}
                onChange={handleInputChange}
                className="form-input"
                min="1"
                max="120"
                required
              />
            </div>
          </div>

          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '16px' }}>
            <div className="form-group">
              <label className="form-label">Email *</label>
              <input
                type="email"
                name="email"
                value={formData.email}
                onChange={handleInputChange}
                className="form-input"
                required
              />
            </div>

            <div className="form-group">
              <label className="form-label">Phone Number *</label>
              <input
                type="tel"
                name="phone"
                value={formData.phone}
                onChange={handleInputChange}
                className="form-input"
                required
              />
            </div>
          </div>

          <div className="form-group">
            <label className="form-label">Reason for Visit</label>
            <textarea
              name="reason"
              value={formData.reason}
              onChange={handleInputChange}
              className="form-input"
              rows="3"
              placeholder="Brief description of your concern"
            />
          </div>

          <button
            type="submit"
            className="btn btn-primary"
            disabled={loading || !selectedSlot}
            style={{ width: '100%' }}
          >
            {loading ? 'Booking...' : 'Book Appointment'}
          </button>
        </form>
      </div>

      {loading && (
        <div className="loading">
          <div className="spinner"></div>
          <p>Booking your appointment...</p>
        </div>
      )}

      {error && (
        <div className="alert alert-error">
          <AlertCircle size={20} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
          {error}
        </div>
      )}

      {result && (
        <div className="alert alert-success">
          <CheckCircle size={20} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
          <div>
            <h4 style={{ marginBottom: '8px' }}>Appointment Confirmed!</h4>
            <p><strong>Appointment ID:</strong> {result.appointmentId}</p>
            <p><strong>Date & Time:</strong> {formatDateTime(result.appointmentDateTime)}</p>
            <p><strong>Doctor:</strong> {result.doctorName}</p>
            <p><strong>Location:</strong> {result.location}</p>
            <p style={{ marginTop: '12px' }}>{result.confirmationMessage}</p>
          </div>
        </div>
      )}
    </div>
  );
}

export default AppointmentScheduler;