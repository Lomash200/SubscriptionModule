import React, { useState } from 'react';
import authService from '../services/authService';
import { useNavigate } from 'react-router-dom';

function RegisterPage() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  const navigate = useNavigate();

  const handleRegister = (e) => {
    e.preventDefault();
    setMessage('');

    authService.register(email, password).then(
      (response) => {
        setMessage(response.data.message + ' Redirecting to login...');
        setTimeout(() => {
          navigate('/login');
        }, 3000);
      },
      (error) => {
        const resMessage = error.response?.data?.message || error.message || 'Network Error';
        setMessage(resMessage);
      }
    );
  };

  return (
    <div>
      <h2>Register</h2>
      <form onSubmit={handleRegister}>
        <div>
          <label>Email:</label>
          <input 
            type="email" 
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required 
          />
        </div>
        <div>
          <label>Password:</label>
          <input 
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            minLength={6}
            required
          />
        </div>
        <button type="submit">Register</button>
      </form>

      {/* Message ko sahi CSS class denge */}
      {message && (
        <p className={message.includes('Successful') ? 'message-success' : 'message-error'}>
          {message}
        </p>
      )}
    </div>
  );
}

export default RegisterPage;