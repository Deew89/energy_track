import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { ChevronLeft, Zap, Info, ShieldAlert, Sparkles, XCircle } from 'lucide-react';
import { costAnalysisApi, applianceApi } from '../api/api';

const CostAnalysis = () => {
  const navigate = useNavigate();
  const [deviceWatts, setDeviceWatts] = useState('');
  const [usageHours, setUsageHours] = useState('3');
  const [estimate, setEstimate] = useState(null);
  const [loading, setLoading] = useState(false);
  const [rate, setRate] = useState('1.50');

  const fetchEstimate = async () => {
    if (!deviceWatts) return;
    setLoading(true);
    try {
      const response = await costAnalysisApi.estimate(deviceWatts, usageHours);
      setEstimate(response.data);
      setRate(response.data.ratePerKwh);
    } catch (error) {
      console.error('Error fetching estimate:', error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    const timer = setTimeout(() => {
      fetchEstimate();
    }, 500);
    return () => clearTimeout(timer);
  }, [deviceWatts, usageHours]);

  return (
    <div className="dashboard-container">
      {/* Header */}
      <header className="header animate-slide-up">
        <button className="btn-nav" onClick={() => navigate(-1)}>
          <ChevronLeft size={24} />
        </button>
        <span className="value" style={{ fontSize: '20px' }}>Cost Analysis</span>
        <div style={{ width: '40px' }}></div>
      </header>

      {/* Input Form */}
      <div className="glass-card animate-slide-up" style={{ padding: '24px', marginBottom: '24px', animationDelay: '0.1s' }}>
        <p className="label" style={{ marginBottom: '16px', display: 'flex', alignItems: 'center', gap: '8px' }}>
          <Info size={16} /> Current Rate: <b>GHS {rate} per kWh</b>
        </p>
        
        <h2 className="section-title" style={{ fontSize: '18px', color: 'white', marginBottom: '24px' }}>Should I Buy a New Device?</h2>

        <div style={{ marginBottom: '20px' }}>
             <label className="label">Device Power (Watts):</label>
             <input 
                type="number" 
                placeholder="e.g. 1200"
                value={deviceWatts}
                onChange={(e) => setDeviceWatts(e.target.value)}
                className="glass-card"
                style={{ width: '100%', padding: '12px', color: 'white', border: '1px solid rgba(255,255,255,0.1)', outline: 'none' }}
             />
        </div>

        <div style={{ marginBottom: '20px' }}>
             <label className="label">Expected Usage (Hours per day):</label>
             <input 
                type="number" 
                placeholder="e.g. 5"
                min="0.1"
                max="24"
                step="0.1"
                value={usageHours}
                onChange={(e) => setUsageHours(e.target.value)}
                className="glass-card"
                style={{ width: '100%', padding: '12px', color: 'white', border: '1px solid rgba(255,255,255,0.1)', outline: 'none' }}
             />
        </div>
      </div>

      {/* Results */}
      {estimate ? (
        <div className="animate-slide-up" style={{ animationDelay: '0.2s' }}>
          <div className="glass-card stats-card" style={{ padding: '24px', marginBottom: '24px', background: 'rgba(79, 195, 247, 0.05)' }}>
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '12px' }}>
                 <span className="label">Estimated Cost</span>
                 <span className="cost-value" style={{ fontSize: '24px', fontWeight: '700' }}>GHS {estimate.dailyCostGhs} / day</span>
            </div>
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', fontSize: '14px', borderTop: '1px solid rgba(255,255,255,0.05)', paddingTop: '12px' }}>
                 <span className="label">Weekly: GHS {estimate.weeklyCostGhs}</span>
                 <span className="label">Monthly: GHS {estimate.monthlyCostGhs}</span>
            </div>
          </div>

          <h2 className="section-title">Recommendations</h2>
          {estimate.recommendations.map((tip, idx) => (
             <div key={idx} className="glass-card appliance-item" style={{ marginBottom: '12px', padding: '16px' }}>
                <div style={{ fontSize: '14px', lineHeight: '1.5' }}>{tip}</div>
             </div>
          ))}

          <div style={{ display: 'flex', gap: '16px', marginTop: '24px' }}>
              <button className="btn-primary" style={{ flex: 1, height: '54px' }}>
                <Sparkles size={20} /> Recommend
              </button>
              <button className="glass-card btn-primary" style={{ flex: 1, height: '54px', background: 'rgba(255, 77, 77, 0.1)', border: '1px solid rgba(255, 77, 77, 0.3)', color: '#ff4d4d' }}>
                 <XCircle size={20} /> Think Again
              </button>
          </div>
        </div>
      ) : (
        <div style={{ textAlign: 'center', padding: '40px', opacity: 0.5 }}>
            <ShieldAlert size={48} style={{ marginBottom: '16px' }} />
            <p className="label">Enter device power to see analysis</p>
        </div>
      )}
    </div>
  );
};

export default CostAnalysis;
