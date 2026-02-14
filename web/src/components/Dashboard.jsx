import React, { useState, useEffect } from 'react';
import '../styles/Dashboard.css';

const Dashboard = ({ userData, onLogout }) => {
  const [user, setUser] = useState(() => userData || {
    username: 'Loading...',
    email: '',
    role: 'CUSTOMER',
    walletBalance: 0
  });
  
  const [laundryItems, _setLaundryItems] = useState([
    { id: 1, type: 'Washing', items: 'Shirts, Pants (5 items)', status: 'WASHING', timeLeft: '25 min', cost: 15.00 },
    { id: 2, type: 'Drying', items: 'Bedsheets (2 items)', status: 'DRYING', timeLeft: '10 min', cost: 10.00 },
    { id: 3, type: 'Ready', items: 'Towels (3 items)', status: 'READY', timeLeft: 'Ready!', cost: 8.00 }
  ]);
  
  const [recentTransactions, _setRecentTransactions] = useState([
    { id: 1, type: 'Laundry Service', amount: -15.00, date: '2026-02-14', time: '10:30 AM' },
    { id: 2, type: 'Wallet Top-up', amount: +50.00, date: '2026-02-13', time: '2:15 PM' },
    { id: 3, type: 'Laundry Service', amount: -12.00, date: '2026-02-12', time: '4:45 PM' }
  ]);

  useEffect(() => {
    // If userData is not passed as prop, fetch current user from backend
    if (!userData) {
      const fetchUserData = async () => {
        try {
          const response = await fetch('http://localhost:8080/api/user/me', {
            method: 'GET',
            credentials: 'include'
          });

          if (response.ok) {
            const data = await response.json();
            if (data.success) {
              setUser(data.data);
            }
          } else {
            console.error('Failed to fetch user data');
          }
        } catch (err) {
          console.error('Error fetching user data:', err);
        }
      };

      fetchUserData();
    }
  }, []);


  const getStatusIcon = (status) => {
    switch (status) {
      case 'WASHING': return '🌀';
      case 'DRYING': return '💨';
      case 'READY': return '✅';
      case 'PENDING': return '⏳';
      default: return '📦';
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'WASHING': return 'status-washing';
      case 'DRYING': return 'status-drying';
      case 'READY': return 'status-ready';
      case 'PENDING': return 'status-pending';
      default: return 'status-default';
    }
  };

  const handleLogout = async () => {
    try {
      // Call backend logout endpoint if available
      await fetch('http://localhost:8080/api/auth/logout', {
        method: 'POST',
        credentials: 'include'
      });
    } catch (err) {
      console.error('Logout error:', err);
    }
    // Call parent callback to handle logout
    onLogout();
  };

  const handleTopUpWallet = () => {
    // Implement wallet top-up
    console.log('Top up wallet...');
  };

  return (
    <div className="dashboard-container">
      <div className="dashboard-background">
        <div className="bubble bubble-1"></div>
        <div className="bubble bubble-2"></div>
        <div className="bubble bubble-3"></div>
      </div>
      
      <div className="dashboard-content">
        {/* Header */}
        <header className="dashboard-header">
          <div className="header-left">
            <div className="logo-container">
              <div className="logo-bubble"></div>
              <h1 className="logo-text">LabaLink</h1>
            </div>
          </div>
          <div className="header-right">
            <div className="user-info">
              <div className="user-avatar">
                {user.username.charAt(0).toUpperCase()}
              </div>
              <div className="user-details">
                <span className="username">{user.username}</span>
                <span className="user-role">{user.role.toLowerCase()}</span>
              </div>
            </div>
            <button className="logout-btn" onClick={handleLogout}>
              Logout
            </button>
          </div>
        </header>

        {/* Main Dashboard */}
        <main className="dashboard-main">
          {/* Stats Cards */}
          <div className="stats-grid">
            <div className="stat-card wallet-card">
              <div className="card-header">
                <h3>Wallet Balance</h3>
                <div className="wallet-icon">💰</div>
              </div>
              <div className="card-value">
                <span className="amount">${user.walletBalance.toFixed(2)}</span>
              </div>
              <button className="top-up-btn" onClick={handleTopUpWallet}>
                Top Up Wallet
              </button>
            </div>

            <div className="stat-card">
              <div className="card-header">
                <h3>Active Loads</h3>
                <div className="stat-icon">🧺</div>
              </div>
              <div className="card-value">
                <span className="count">{laundryItems.filter(item => item.status !== 'READY').length}</span>
                <span className="label">In Progress</span>
              </div>
            </div>

            <div className="stat-card">
              <div className="card-header">
                <h3>Ready for Pickup</h3>
                <div className="stat-icon">📦</div>
              </div>
              <div className="card-value">
                <span className="count">{laundryItems.filter(item => item.status === 'READY').length}</span>
                <span className="label">Items</span>
              </div>
            </div>
          </div>

          {/* Laundry Status */}
          <div className="section">
            <h2 className="section-title">Current Laundry Status</h2>
            <div className="laundry-grid">
              {laundryItems.map(item => (
                <div key={item.id} className={`laundry-card ${getStatusColor(item.status)}`}>
                  <div className="laundry-header">
                    <div className="status-badge">
                      <span className="status-icon">{getStatusIcon(item.status)}</span>
                      <span className="status-text">{item.status}</span>
                    </div>
                    <span className="cost">${item.cost.toFixed(2)}</span>
                  </div>
                  <div className="laundry-content">
                    <h4 className="laundry-type">{item.type}</h4>
                    <p className="laundry-items">{item.items}</p>
                    <div className="time-left">
                      <span className="time-label">Time Remaining:</span>
                      <span className="time-value">{item.timeLeft}</span>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          </div>

          {/* Recent Transactions */}
          <div className="section">
            <h2 className="section-title">Recent Transactions</h2>
            <div className="transactions-container">
              {recentTransactions.map(transaction => (
                <div key={transaction.id} className="transaction-item">
                  <div className="transaction-left">
                    <div className={`transaction-icon ${transaction.amount > 0 ? 'positive' : 'negative'}`}>
                      {transaction.amount > 0 ? '⬆️' : '⬇️'}
                    </div>
                    <div className="transaction-details">
                      <span className="transaction-type">{transaction.type}</span>
                      <span className="transaction-date">{transaction.date} at {transaction.time}</span>
                    </div>
                  </div>
                  <div className="transaction-right">
                    <span className={`transaction-amount ${transaction.amount > 0 ? 'positive' : 'negative'}`}>
                      {transaction.amount > 0 ? '+' : ''}${Math.abs(transaction.amount).toFixed(2)}
                    </span>
                  </div>
                </div>
              ))}
            </div>
          </div>
        </main>
      </div>
    </div>
  );
};

export default Dashboard;
