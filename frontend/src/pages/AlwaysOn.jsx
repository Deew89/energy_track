import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { ChevronLeft, Zap, Shield, Wifi, Refrigerator, Smartphone, Tv, Plus } from 'lucide-react';
import { applianceApi, dashboardApi } from '../api/api';

const AlwaysOn = () => {
  const navigate = useNavigate();
  const [devices, setDevices] = useState([]);
  const [loading, setLoading] = useState(true);
  const [totalPower, setTotalPower] = useState(0);
  const [dailyCost, setDailyCost] = useState(0);

  useEffect(() => {
    fetchDevices();
  }, []);

  const fetchDevices = async () => {
    try {
      setLoading(true);
      const response = await applianceApi.get247();
      setDevices(response.data);
      
      const total = response.data.reduce((sum, d) => sum + d.powerWatts, 0);
      const cost = response.data.reduce((sum, d) => sum + d.dailyCostGhs, 0);
      
      setTotalPower(total);
      setDailyCost(cost.toFixed(2));
    } catch (error) {
      console.error('Error fetching always-on devices:', error);
    } finally {
      setLoading(false);
    }
  };

  const getIcon = (name) => {
    const lowerName = name.toLowerCase();
    if (lowerName.includes('fridge') || lowerName.includes('refr')) return <Refrigerator className="text-white" size={32} />;
    if (lowerName.includes('wifi') || lowerName.includes('router')) return <Wifi className="text-green-400" size={32} />;
    if (lowerName.includes('camera') || lowerName.includes('security')) return <Shield className="text-red-400" size={32} />;
    return <Zap className="text-yellow-400" size={32} />;
  };

  if (loading) {
    return (
      <div className="dashboard-container" style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', height: '80vh' }}>
        <div className="bolt-icon"><Zap size={48} /></div>
      </div>
    );
  }

  return (
    <div className="dashboard-container">
      {/* Header */}
      <header className="header animate-slide-up">
        <button className="btn-nav" onClick={() => navigate(-1)}>
          <ChevronLeft size={24} />
        </button>
        <div className="app-logo">
          <Zap className="bolt-icon" fill="currentColor" />
          <span>24/7 Devices</span>
        </div>
        <div style={{ width: '40px' }}></div>
      </header>

      {/* Device List */}
      <div className="animate-slide-up" style={{ animationDelay: '0.1s' }}>
        {devices.length > 0 ? (
          devices.map((device, idx) => (
            <div key={device.id || idx} className="glass-card appliance-item" style={{ padding: '20px', marginBottom: '16px' }}>
              <div className="appliance-info" style={{ gap: '20px' }}>
                <div className="icon-wrapper" style={{ width: '64px', height: '64px', borderRadius: '16px' }}>
                  {getIcon(device.name)}
                </div>
                <div>
                   <span className="value" style={{ fontSize: '18px', display: 'block' }}>{device.name}</span>
                   <span className="label" style={{ fontSize: '12px' }}>Always On</span>
                </div>
              </div>
              <div style={{ textAlign: 'right' }}>
                 <span className="value" style={{ fontSize: '18px', display: 'block' }}>{device.powerWatts} watts</span>
                 <span className="label" style={{ fontSize: '12px' }}>GHS {device.dailyCostGhs}/day</span>
              </div>
            </div>
          ))
        ) : (
          <div style={{ textAlign: 'center', padding: '60px', opacity: 0.5 }}>
              <Shield size={64} style={{ marginBottom: '16px' }} />
              <p className="label">No always-on devices found</p>
              <button 
                className="btn-primary" 
                style={{ marginTop: '24px', marginInline: 'auto' }}
                onClick={() => navigate('/add-device')}
              >
                  <Plus size={20} /> Add One
              </button>
          </div>
        )}
      </div>

      {/* Summary Footer Card */}
      {devices.length > 0 && (
        <div className="glass-card animate-slide-up" style={{ animationDelay: '0.3s', padding: '24px', marginTop: '32px', background: 'rgba(255, 255, 255, 0.03)' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '12px' }}>
             <span className="label">Total Power:</span>
             <span className="value" style={{ fontSize: '20px' }}>{totalPower} watts</span>
          </div>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', borderTop: '1px solid rgba(255,255,255,0.05)', paddingTop: '16px' }}>
             <span className="label" style={{ fontSize: '16px' }}>Daily Cost:</span>
             <span className="cost-value" style={{ fontSize: '22px', fontWeight: '700' }}>GHS {dailyCost}</span>
          </div>
        </div>
      )}
    </div>
  );
};

export default AlwaysOn;
