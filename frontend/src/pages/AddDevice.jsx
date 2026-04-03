import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { ChevronLeft, Zap, Save } from 'lucide-react';
import { applianceApi } from '../api/api';

const AddDevice = () => {
  const navigate = useNavigate();
  const [formData, setFormData] = useState({
    name: '',
    category: 'DAILY',
    powerWatts: '',
    usageHoursPerDay: '',
    usageFrequency: 1
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      // Basic validation
      if (!formData.name || !formData.powerWatts || !formData.usageHoursPerDay) {
        throw new Error('Please fill in all required fields');
      }

      const payload = {
        ...formData,
        powerWatts: parseInt(formData.powerWatts),
        usageHoursPerDay: parseFloat(formData.usageHoursPerDay),
        usageFrequency: parseInt(formData.usageFrequency) || 1
      };

      await applianceApi.create(payload);
      navigate('/'); // Go back to dashboard on success
    } catch (err) {
      setError(err.response?.data?.message || err.message || 'Failed to add device');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="dashboard-container">
      {/* Header */}
      <header className="header animate-slide-up">
        <button className="btn-nav" onClick={() => navigate(-1)}>
          <ChevronLeft size={24} />
        </button>
        <span className="value" style={{ fontSize: '20px' }}>Add Device</span>
        <div style={{ width: '40px' }}></div> {/* Spacer */}
      </header>

      <form className="animate-slide-up" style={{ animationDelay: '0.1s' }} onSubmit={handleSubmit}>
        <div className="glass-card" style={{ padding: '24px', display: 'flex', flexDirection: 'column', gap: '20px' }}>
          
          <div>
            <label className="label">Device Name:</label>
            <input 
              type="text" 
              name="name"
              placeholder="e.g. Air Conditioner"
              value={formData.name}
              onChange={handleChange}
              className="glass-card"
              style={{ width: '100%', padding: '12px', color: 'white', border: '1px solid rgba(255,255,255,0.1)', outline: 'none' }}
              required
            />
          </div>

          <div>
            <label className="label">Category:</label>
            <select 
              name="category"
              value={formData.category}
              onChange={handleChange}
              className="glass-card"
              style={{ width: '100%', padding: '12px', color: 'white', border: '1px solid rgba(255,255,255,0.1)', outline: 'none', appearance: 'none' }}
              required
            >
              <option value="ALWAYS_ON">Always On (24/7)</option>
              <option value="DAILY">Daily Use</option>
              <option value="WEEKLY">Weekly Use</option>
              <option value="MONTHLY">Monthly Use</option>
            </select>
          </div>

          <div>
            <label className="label">Power Consumption (Watts):</label>
            <input 
              type="number" 
              name="powerWatts"
              placeholder="e.g. 1200"
              value={formData.powerWatts}
              onChange={handleChange}
              className="glass-card"
              style={{ width: '100%', padding: '12px', color: 'white', border: '1px solid rgba(255,255,255,0.1)', outline: 'none' }}
              required
            />
          </div>

          <div>
            <label className="label">Usage Time (Hours per day):</label>
            <div style={{ position: 'relative' }}>
              <select 
                name="usageHoursPerDay"
                value={formData.usageHoursPerDay}
                onChange={handleChange}
                className="glass-card"
                style={{ width: '100%', padding: '12px', color: 'white', border: '1px solid rgba(255,255,255,0.1)', outline: 'none', appearance: 'none' }}
                required
              >
                <option value="">Select Hours</option>
                {[...Array(24)].map((_, i) => (
                  <option key={i+1} value={i+1}>{i+1} hours per day</option>
                ))}
              </select>
            </div>
          </div>

          {error && <div style={{ color: '#ff4d4d', fontSize: '14px' }}>{error}</div>}

          <button 
            type="submit" 
            className="btn-primary" 
            style={{ marginTop: '12px', width: '100%' }}
            disabled={loading}
          >
            <Zap size={20} fill={loading ? 'none' : 'currentColor'} />
            {loading ? 'Adding...' : 'Add Device'}
          </button>
        </div>
      </form>
    </div>
  );
};

export default AddDevice;
