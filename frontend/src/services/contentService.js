import axios from 'axios';

const API_URL = 'http://localhost:8080/api/content';

// Helper function: Token ko localStorage se nikaalna
const getToken = () => {
  return localStorage.getItem('token');
};

// Function 1: Free content fetch karna
const getFreeContent = () => {
  return axios.get(API_URL + '/free'); // Iske liye token nahi chahiye
};

// Function 2: Premium content fetch karna
const getPremiumContent = () => {
  // Iske liye token bhejna zaroori hai
  return axios.get(API_URL + '/premium', {
    headers: { Authorization: 'Bearer ' + getToken() } 
  });
};

const contentService = {
  getFreeContent,
  getPremiumContent,
};

export default contentService;