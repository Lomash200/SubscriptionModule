import './App.css'; // Yeh file ab CSS classes load kar rahi hai
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import HomePage from './pages/HomePage';
import LoginPage from './pages/LoginPage';
import PricingPage from './pages/PricingPage';
import { useAuth } from './context/AuthContext';
import FreeContentPage from './pages/FreeContentPage';
import PremiumContentPage from './pages/PremiumContentPage';
import RegisterPage from './pages/RegisterPage';

function App() {
  
  const auth = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    auth.logout();
    navigate('/login');
  };

  return (
    <div className="App">
      
      {/* 1. Navigation bar ko update kiya gaya */}
      <nav>
        {/* Left side links */}
        <div className="nav-left">
          <Link to="/">Home</Link>
          <Link to="/pricing">Pricing</Link>
          <Link to="/free-content">Free Content</Link>
          <Link to="/premium-content">Premium Content</Link>
        </div>
        
        {/* Right side login/logout */}
        <div className="nav-right">
          {auth.isAuthenticated ? (
            <>
              <span>Welcome, {auth.userEmail}</span>
              <button onClick={handleLogout}>Logout</button>
            </>
          ) : (
            <>
              <Link to="/login">Login</Link>
              <Link to="/register">Register</Link>
            </>
          )}
        </div>
      </nav>

      {/* 2. Page content ko ek container mein daal diya */}
      <div className="page-container">
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/pricing" element={<PricingPage />} />
          <Route path="/free-content" element={<FreeContentPage />} />
          <Route path="/premium-content" element={<PremiumContentPage />} />
        </Routes>
      </div>
      
    </div>
  );
}

export default App;