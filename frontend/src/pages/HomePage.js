import React from 'react';
import { useAuth } from '../context/AuthContext'; // Context ko import karo
import { Link } from 'react-router-dom'; // Links ke liye

function HomePage() {
  
  // 1. Auth context se data nikalo
  const auth = useAuth();
  const isLoggedIn = auth.isAuthenticated;

  return (
    <div>
      {/* 2. Dynamic Welcome Message */}
      <h2>
        {isLoggedIn 
          ? `Welcome back, ${auth.userEmail}!` 
          : 'Welcome to Mini-Stream!'}
      </h2>
      
      <p>Your new favorite place for exclusive, premium content.</p>

      {/* 3. Dynamic "Call to Action" buttons */}
      <div className="cta-buttons">
        {!isLoggedIn ? (
          // Agar logged-out hai
          <>
            <Link to="/login"><button>Login</button></Link>
            <Link to="/register"><button>Register</button></Link>
          </>
        ) : (
          // Agar logged-in hai
          <>
            <Link to="/premium-content"><button>View Premium</button></Link>
            <Link to="/pricing"><button>Browse Plans</button></Link>
          </>
        )}
      </div>

      <hr style={{ margin: '40px 0' }} />

      {/* 4. Dummy Content Showcase */}
      <h3>Trending Now</h3>
      <div className="content-showcase">
        <div className="placeholder-card">[Trending Video 1]</div>
        <div className="placeholder-card">[Trending Video 2]</div>
        <div className="placeholder-card">[Trending Video 3]</div>
      </div>

      <h3 style={{marginTop: '30px'}}>New Releases</h3>
      <div className="content-showcase">
        <div className="placeholder-card">[New Release 1]</div>
        <div className="placeholder-card">[New Release 2]</div>
      </div>

    </div>
  );
}

export default HomePage;