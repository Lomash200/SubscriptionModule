import React, { useState, useEffect } from 'react';
import contentService from '../services/contentService';
import { Link } from 'react-router-dom'; // Pricing page pe link karne ke liye

function PremiumContentPage() {
  const [content, setContent] = useState('');
  const [error, setError] = useState(false);

  useEffect(() => {
    contentService.getPremiumContent().then(
      (response) => {
        // Success! User subscribed hai
        setContent(response.data);
        setError(false);
      },
      (err) => {
        // Error!
        setError(true);
        if (err.response && (err.response.status === 401 || err.response.status === 403)) {
          // Backend ne bola: "Subscription nahi hai" (403) ya "Token galat hai" (401)
          setContent(err.response.data.message); // e.g., "Error: You must have an active subscription..."
        } else {
          setContent('Could not load premium content.');
        }
      }
    );
  }, []);

  return (
    <div>
      <h2>Premium Content</h2>
      
      {/* Agar error nahi hai, toh content dikhao */}
      {!error && <p style={{ color: 'green' }}>{content}</p>}
      
      {/* Agar error hai, toh error message aur subscribe button dikhao */}
      {error && (
        <div style={{ color: 'red' }}>
          <p>{content}</p>
          <Link to="/pricing">
            <button>Subscribe Now</button>
          </Link>
        </div>
      )}
    </div>
  );
}

export default PremiumContentPage;