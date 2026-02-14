import React, { useState } from 'react';
import '../styles/Register.css';

const Register = ({ onRegisterSuccess, onNavigateToLogin }) => {
  const [formData, setFormData] = useState({
    username: '',
    email: '',
    password: '',
    confirmPassword: '',
    role: 'CUSTOMER'
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
    setError(''); // Clear error when user types
  };

  const validateForm = () => {
    if (formData.password !== formData.confirmPassword) {
      setError('Passwords do not match');
      return false;
    }
    if (formData.password.length < 6) {
      setError('Password must be at least 6 characters long');
      return false;
    }
    if (!formData.email.includes('@')) {
      setError('Please enter a valid email address');
      return false;
    }
    return true;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validateForm()) return;
    
    setLoading(true);
    setError('');
    setSuccess('');

    try {
      const response = await fetch('http://localhost:8080/api/auth/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        credentials: 'include',
        body: JSON.stringify({
          username: formData.username,
          email: formData.email,
          password: formData.password,
          confirmPassword: formData.confirmPassword,
          role: formData.role
        })
      });

      const data = await response.json();

      if (response.ok && data.success) {
        setSuccess('Account created successfully! Redirecting to login...');
        // Reset form and navigate to login after a short delay
        setTimeout(() => {
          setFormData({
            username: '',
            email: '',
            password: '',
            confirmPassword: '',
            role: 'CUSTOMER'
          });
          onRegisterSuccess();
        }, 1500);
      } else {
        setError(data.message || 'Registration failed. Please try again.');
      }
    } catch (err) {
      setError('Connection error. Make sure the backend is running on http://localhost:8080');
      console.error('Registration error:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="register-container">
      <div className="register-background">
        <div className="bubble bubble-1"></div>
        <div className="bubble bubble-2"></div>
        <div className="bubble bubble-3"></div>
        <div className="bubble bubble-4"></div>
        <div className="bubble bubble-5"></div>
        <div className="bubble bubble-6"></div>
      </div>
      
      <div className="register-content">
        <div className="register-card">
          <div className="register-header">
            <div className="logo-container">
              <div className="logo-bubble"></div>
              <h1 className="logo-text">LabaLink</h1>
            </div>
            <p className="register-subtitle">Join Our Clean Community</p>
          </div>

          <form className="register-form" onSubmit={handleSubmit}>
            {error && <div className="error-message">{error}</div>}
            {success && <div className="success-message">{success}</div>}
            
            <div className="form-group">
              <label className="form-label">Username</label>
              <div className="input-container">
                <input
                  type="text"
                  name="username"
                  value={formData.username}
                  onChange={handleChange}
                  className="form-input"
                  placeholder="Choose a username"
                  required
                />
                <div className="input-ripple"></div>
              </div>
            </div>

            <div className="form-group">
              <label className="form-label">Email Address</label>
              <div className="input-container">
                <input
                  type="email"
                  name="email"
                  value={formData.email}
                  onChange={handleChange}
                  className="form-input"
                  placeholder="Enter your email"
                  required
                />
                <div className="input-ripple"></div>
              </div>
            </div>

            <div className="form-row">
              <div className="form-group">
                <label className="form-label">Password</label>
                <div className="input-container">
                  <input
                    type="password"
                    name="password"
                    value={formData.password}
                    onChange={handleChange}
                    className="form-input"
                    placeholder="Create password"
                    required
                  />
                  <div className="input-ripple"></div>
                </div>
              </div>

              <div className="form-group">
                <label className="form-label">Confirm Password</label>
                <div className="input-container">
                  <input
                    type="password"
                    name="confirmPassword"
                    value={formData.confirmPassword}
                    onChange={handleChange}
                    className="form-input"
                    placeholder="Confirm password"
                    required
                  />
                  <div className="input-ripple"></div>
                </div>
              </div>
            </div>

            <div className="form-group">
              <label className="form-label">Account Type</label>
              <div className="role-selection">
                <div className="radio-group">
                  <label className={`radio-option ${formData.role === 'CUSTOMER' ? 'active' : ''}`}>
                    <input
                      type="radio"
                      name="role"
                      value="CUSTOMER"
                      checked={formData.role === 'CUSTOMER'}
                      onChange={handleChange}
                    />
                    <div className="radio-custom"></div>
                    <div className="role-info">
                      <span className="role-title">Customer</span>
                      <span className="role-desc">Track your laundry & manage wallet</span>
                    </div>
                  </label>
                  
                  <label className={`radio-option ${formData.role === 'ATTENDANT' ? 'active' : ''}`}>
                    <input
                      type="radio"
                      name="role"
                      value="ATTENDANT"
                      checked={formData.role === 'ATTENDANT'}
                      onChange={handleChange}
                    />
                    <div className="radio-custom"></div>
                    <div className="role-info">
                      <span className="role-title">Attendant</span>
                      <span className="role-desc">Manage laundry operations</span>
                    </div>
                  </label>
                </div>
              </div>
            </div>

            <button 
              type="submit" 
              className={`register-button ${loading ? 'loading' : ''}`}
              disabled={loading}
            >
              {loading ? (
                <div className="loading-spinner">
                  <div className="spinner"></div>
                  <span>Creating Account...</span>
                </div>
              ) : (
                'Create Account'
              )}
            </button>
          </form>

          <div className="register-footer">
            <div className="divider">
              <span>or</span>
            </div>
            <p className="login-link">
              Already have an account? <a href="#login" onClick={(e) => { e.preventDefault(); onNavigateToLogin(); }}>Sign In</a>
            </p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Register;
