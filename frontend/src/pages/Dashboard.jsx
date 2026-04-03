import React, { useState, useEffect } from 'react';
import { 
  Zap, Bell, ArrowRight, Wind, Smartphone, 
  Tv, Wifi, Shield, Microwave, WashingMachine,
  Timer, Refrigerator
} from 'lucide-react';
import { dashboardApi } from '../api/api';

const Dashboard = () => {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      setLoading(true);
      const response = await dashboardApi.getSummary();
      setData(response.data);
    } catch (error) {
      console.error('Error fetching dashboard data:', error);
    } finally {
      setLoading(false);
    }
  };

  const getIcon = (name) => {
    const lowerName = name.toLowerCase();
    if (lowerName.includes('air conditioner') || lowerName.includes('ac')) return <Wind className="text-blue-400" size={24} />;
    if (lowerName.includes('fridge') || lowerName.includes('refr')) return <Refrigerator className="text-white" size={24} />;
    if (lowerName.includes('phone') || lowerName.includes('charger')) return <Smartphone className="text-blue-200" size={24} />;
    if (lowerName.includes('tv')) return <Tv className="text-purple-400" size={24} />;
    if (lowerName.includes('wifi') || lowerName.includes('router')) return <Wifi className="text-green-400" size={24} />;
    if (lowerName.includes('camera') || lowerName.includes('security')) return <Shield className="text-red-400" size={24} />;
    if (lowerName.includes('microwave')) return <Microwave className="text-yellow-200" size={24} />;
    if (lowerName.includes('washing')) return <WashingMachine className="text-blue-300" size={24} />;
    return <Zap className="text-yellow-400" size={24} />;
  };

  if (loading) {
    return (
      <div className="dashboard-container" style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', height: '80vh' }}>
        <div className="bolt-icon"><Zap size={48} /></div>
      </div>
    );
  }

  const dailyUsage = data?.appliances.filter(a => a.category === 'DAILY') || [];
  const intermittentUsage = data?.appliances.filter(a => a.category === 'WEEKLY' || a.category === 'MONTHLY') || [];

  return (
    <div className="dashboard-container">
      {/* Header */}
      <header className="header animate-slide-up">
        <div className="app-logo">
          <Zap className="bolt-icon" fill="currentColor" />
          <span>Electricity Tracker</span>
        </div>
        <button className="btn-nav">
          <Bell size={20} />
        </button>
      </header>

      {/* Summary Cards */}
      <div className="summary-grid">
        <div className="glass-card stats-card animate-slide-up" style={{ animationDelay: '0.1s' }}>
          <span className="label">Daily Usage</span>
          <span className="value">{data?.totalDailyKwh || '0'} kWh</span>
        </div>
        <div className="glass-card stats-card animate-slide-up" style={{ animationDelay: '0.2s' }}>
          <span className="label">Estimated Cost</span>
          <span className="value cost-value">GHS {data?.totalDailyCostGhs || '0.00'}</span>
        </div>
      </div>

      {/* Track Devices Button */}
      <div className="glass-card animate-slide-up" style={{ animationDelay: '0.3s', marginBottom: '32px' }}>
        <div className="appliance-item">
          <div className="appliance-info">
             <div className="bolt-icon"><Zap size={24} /></div>
             <span className="value" style={{ fontSize: '16px' }}>Track Your Devices</span>
          </div>
          <ArrowRight size={20} />
        </div>
      </div>

      {/* Daily Usage List */}
      <section className="animate-slide-up" style={{ animationDelay: '0.4s' }}>
        <h2 className="section-title">Daily Usage</h2>
        {dailyUsage.map((item, idx) => (
          <div key={item.id || idx} className="glass-card appliance-item">
            <div className="appliance-info">
              <div className="icon-wrapper">
                {getIcon(item.name)}
              </div>
              <div>
                <div className="value" style={{ fontSize: '15px' }}>{item.name}</div>
              </div>
            </div>
            <div className="value" style={{ fontSize: '14px', color: 'var(--accent-blue)' }}>
               {item.usageHoursPerDay} hrs <span style={{ color: 'var(--text-dim)', marginLeft: '8px' }}>›</span>
            </div>
          </div>
        ))}
      </section>

      {/* Weekly/Monthly List */}
      <section className="animate-slide-up" style={{ animationDelay: '0.5s', marginTop: '24px' }}>
        <h2 className="section-title">Weekly/Monthly</h2>
        {intermittentUsage.map((item, idx) => (
          <div key={item.id || idx} className="glass-card appliance-item">
            <div className="appliance-info">
              <div className="icon-wrapper">
                {getIcon(item.name)}
              </div>
              <div>
                <div className="value" style={{ fontSize: '15px' }}>{item.name}</div>
              </div>
            </div>
            <div className="value" style={{ fontSize: '14px', color: 'rgba(255, 255, 255, 0.9)' }}>
               {item.usageFrequency}x / {item.category.toLowerCase().replace('ly', '')} <span style={{ color: 'var(--text-dim)', marginLeft: '8px' }}>›</span>
            </div>
          </div>
        ))}
      </section>

      {/* Bottom Summary (Total Monthly) */}
      <div className="glass-card animate-slide-up" style={{ animationDelay: '0.6s', marginTop: '32px', padding: '20px', textAlign: 'center' }}>
        <span className="label" style={{ display: 'block', fontSize: '14px' }}>Approx. Monthly Cost</span>
        <span className="cost-value" style={{ fontSize: '24px', fontWeight: '700' }}>GHS {data?.totalMonthlyCostGhs || '0.00'}</span>
      </div>
    </div>
  );
};

export default Dashboard;
