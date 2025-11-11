import axios from 'axios';

// Backend API URL
const API_URL = 'http://localhost:8080/api/payment';

// Helper function: Token ko localStorage se nikaalna
const getToken = () => {
  return localStorage.getItem('token');
};

// Function 1: Saare plans fetch karna
const getPlans = () => {
  return axios.get(API_URL + '/plans', {
    headers: { Authorization: 'Bearer ' + getToken() }
  });
};

// Function 2: Naya order create karna (Razorpay ke liye)
const createOrder = (planId) => {
  return axios.post(API_URL + '/create-order', 
    { planId: planId },
    { headers: { Authorization: 'Bearer ' + getToken() } }
  );
};

// Function 3: Payment ko verify karna (Razorpay ke liye)
const verifyPayment = (paymentData) => {
  return axios.post(API_URL + '/verify', 
    paymentData, 
    { headers: { Authorization: 'Bearer ' + getToken() } }
  );
};

// --- YEH NAYA FUNCTION ADD HUA HAI (TESTING KE LIYE) ---
const createDummySubscription = (planId) => {
  return axios.post(API_URL + '/create-dummy-subscription',
    { planId: planId }, // Body mein planId bhejo
    { headers: { Authorization: 'Bearer ' + getToken() } } // Token bhejo
  );
};
// --- --- --- --- --- --- --- --- --- --- --- ---


const paymentService = {
  getPlans,
  createOrder,
  verifyPayment,
  createDummySubscription // <-- Isse yahaan bhi add kar diya
};

export default paymentService;