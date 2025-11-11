import axios from 'axios';

// Hamara backend server port 8080 par chal raha hai
const API_URL = 'http://localhost:8080/api/auth';

// Login function
const login = (email, password) => {
  // Yeh /api/auth/login pe POST request bhejega
  return axios.post(API_URL + '/login', {
    email: email,
    password: password,
  });
  // Yeh promise return karega
};

// Register function (baad mein use kar sakte hain)
const register = (email, password) => {
  return axios.post(API_URL + '/register', {
    email: email,
    password: password,
  });
};

// Saare functions ko export kar do
const authService = {
  login,
  register,
};

export default authService;