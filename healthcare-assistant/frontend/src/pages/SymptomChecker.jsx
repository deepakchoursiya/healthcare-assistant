import { useState } from 'react';
import { symptomService } from '../services/api';
import { AlertCircle, CheckCircle, Plus, X } from 'lucide-react';

function SymptomChecker() {
  const [formData, setFormData] = useState({
    patientName: '',
    age: '',
    gender: '',
    symptoms: ['']
  });
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSymptomChange = (index, value) => {
    const newSymptoms = [...formData.symptoms];
    newSymptoms[index] = value;
    setFormData({
      ...formData,
      symptoms: newSymptoms
    });
  };

  const addSymptom = () => {
    setFormData({
      ...formData,
      symptoms: [...formData.symptoms, '']
    });
  };

  const removeSymptom = (index) => {
    if (formData.symptoms.length > 1) {
      const newSymptoms = formData.symptoms.filter((_, i) => i !== index);
      setFormData({
        ...formData,
        symptoms: newSymptoms
      });
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    setResult(null);

    try {
      const filteredSymptoms = formData.symptoms.filter(s => s.trim() !== '');
      const requestData = {
        ...formData,
        symptoms: filteredSymptoms,
        age: parseInt(formData.age)
      };

      const response = await symptomService.checkSymptoms(requestData);
      setResult(response);
    } catch (err) {
      setError('Failed to analyze symptoms. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const getSeverityColor = (severity) => {
    switch (severity?.toUpperCase()) {
      case 'HIGH': return '#dc3545';
      case 'MODERATE': return '#ffc107';
      case 'LOW': return '#28a745';
      default: return '#6c757d';
    }
  };

  return (
    <div>
      <div className="card">
        <h2 style={{ marginBottom: '24px', color: '#333' }}>Symptom Checker</h2>
        
        <form onSubmit={handleSubmit}>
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

          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '16px' }}>
            <div className="form-group">
              <label className="form-label">Age</label>
              <input
                type="number"
                name="age"
                value={formData.age}
                onChange={handleInputChange}
                className="form-input"
                min="1"
                max="120"
              />
            </div>

            <div className="form-group">
              <label className="form-label">Gender</label>
              <select
                name="gender"
                value={formData.gender}
                onChange={handleInputChange}
                className="form-input"
              >
                <option value="">Select Gender</option>
                <option value="male">Male</option>
                <option value="female">Female</option>
                <option value="other">Other</option>
              </select>
            </div>
          </div>

          <div className="form-group">
            <label className="form-label">Symptoms *</label>
            {formData.symptoms.map((symptom, index) => (
              <div key={index} style={{ display: 'flex', gap: '8px', marginBottom: '8px' }}>
                <input
                  type="text"
                  value={symptom}
                  onChange={(e) => handleSymptomChange(index, e.target.value)}
                  className="form-input"
                  placeholder="Describe your symptom"
                  required={index === 0}
                />
                {formData.symptoms.length > 1 && (
                  <button
                    type="button"
                    onClick={() => removeSymptom(index)}
                    style={{ padding: '8px', border: 'none', background: '#dc3545', color: 'white', borderRadius: '4px' }}
                  >
                    <X size={16} />
                  </button>
                )}
              </div>
            ))}
            <button
              type="button"
              onClick={addSymptom}
              style={{ display: 'flex', alignItems: 'center', gap: '8px', padding: '8px 16px', border: '1px solid #ddd', background: 'white', borderRadius: '4px', cursor: 'pointer' }}
            >
              <Plus size={16} />
              Add Another Symptom
            </button>
          </div>

          <button
            type="submit"
            className="btn btn-primary"
            disabled={loading}
            style={{ width: '100%' }}
          >
            {loading ? 'Analyzing...' : 'Check Symptoms'}
          </button>
        </form>
      </div>

      {loading && (
        <div className="loading">
          <div className="spinner"></div>
          <p>Analyzing your symptoms...</p>
        </div>
      )}

      {error && (
        <div className="alert alert-error">
          <AlertCircle size={20} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
          {error}
        </div>
      )}

      {result && (
        <div className="card">
          <h3 style={{ marginBottom: '20px', color: '#333' }}>Analysis Results</h3>
          
          <div style={{ marginBottom: '20px' }}>
            <h4 style={{ marginBottom: '8px' }}>Diagnosis</h4>
            <p style={{ fontSize: '18px', color: '#333' }}>{result.diagnosis}</p>
          </div>

          <div style={{ marginBottom: '20px' }}>
            <h4 style={{ marginBottom: '8px' }}>Severity Level</h4>
            <span
              style={{
                padding: '4px 12px',
                borderRadius: '20px',
                color: 'white',
                backgroundColor: getSeverityColor(result.severity),
                fontWeight: 'bold'
              }}
            >
              {result.severity}
            </span>
          </div>

          <div style={{ marginBottom: '20px' }}>
            <h4 style={{ marginBottom: '8px' }}>Recommendation</h4>
            <p style={{ color: '#333' }}>{result.recommendation}</p>
          </div>

          {result.possibleConditions && result.possibleConditions.length > 0 && (
            <div style={{ marginBottom: '20px' }}>
              <h4 style={{ marginBottom: '8px' }}>Possible Conditions</h4>
              <ul style={{ paddingLeft: '20px' }}>
                {result.possibleConditions.map((condition, index) => (
                  <li key={index} style={{ marginBottom: '4px' }}>{condition}</li>
                ))}
              </ul>
            </div>
          )}

          <div className="alert alert-error">
            <AlertCircle size={20} style={{ marginRight: '8px', verticalAlign: 'middle' }} />
            <strong>Disclaimer:</strong> {result.disclaimer}
          </div>
        </div>
      )}
    </div>
  );
}

export default SymptomChecker;