import React, { useState, useEffect } from 'react';
import paymentService from '../services/paymentService'; // Hamari payment service

function PricingPage() {
  const [plans, setPlans] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState('');

  useEffect(() => {
    paymentService.getPlans()
      .then(response => {
        setPlans(response.data);
        setLoading(false);
      })
      .catch(error => {
        if (error.response && (error.response.status === 401 || error.response.status === 403)) {
          setMessage('You must be logged in to see plans. Redirecting to login...');
          setTimeout(() => {
            window.location.href = '/login';
          }, 3000);
        } else {
          setMessage('Error fetching plans.');
        }
        setLoading(false);
      });
  }, []);

  // --- YEH FUNCTION POORA BADAL GAYA HAI (DUMMY VERSION) ---
  const handlePayment = (plan) => {
    setMessage(`Activating dummy subscription for ${plan.name}...`);

    // Step 1: Seedha hamara naya dummy function call karo
    // (Yeh paymentService.js se aa raha hai)
    paymentService.createDummySubscription(plan.id)
      .then(response => {
        // Step 2: Backend ne bola "subscription activated!"
        setMessage(response.data.message);
        alert('Success! Your DEMO subscription is now active.');
      })
      .catch(error => {
        // Step 3: Agar koi error aaya
        const resMessage = error.response?.data?.message || 'Error activating dummy subscription';
        setMessage(resMessage);
        console.error("Dummy sub error:", error);
      });
  };
  // --- --- --- --- --- --- --- --- --- --- --- ---

  if (loading) {
    return <h2>Loading Plans...</h2>;
  }

  return (
    <div>
      <h2>Choose Your Plan</h2>
      
      {message && (
        <p className={message.includes('Activated') ? 'message-success' : 'message-error'}>
          {message}
        </p>
      )}
      
      <div className="pricing-container">
        {plans.map(plan => (
          <div key={plan.id} className="plan-card">
            <h3>{plan.name}</h3>
            <h4>₹{plan.price}</h4>
            <p>{plan.durationInDays} days</p>
            {/* Button ka text bhi badal diya hai */}
            <button onClick={() => handlePayment(plan)}>
              Buy Now (Demo)
            </button>
          </div>
        ))}
      </div>
    </div>
  );
}

export default PricingPage;