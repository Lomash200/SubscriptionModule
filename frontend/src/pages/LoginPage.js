import React, { useState } from 'react';
import authService from '../services/authService';
import { useAuth } from '../context/AuthContext';
import { useNavigate } from 'react-router-dom';

function LoginPage() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  const auth = useAuth();
  const navigate = useNavigate();

  const handleLogin = (e) => {
    e.preventDefault();
    setMessage('');

    authService.login(email, password).then(
      (response) => {
        const { token, email } = response.data;
        auth.login(token, email);
        navigate('/'); // Redirect home
      },
      (error) => {
        const resMessage = error.response?.data?.message || error.message || 'Network Error';
        setMessage(resMessage);
      }
    );
  };

  return (
    <div>
      <h2>Login</h2>
      <form onSubmit={handleLogin}>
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
            required
          />
        </div>
        <button type="submit">Login</button>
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

export default LoginPage;