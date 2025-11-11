import React, { createContext, useState, useContext } from 'react';

// 1. Naya context create karo
const AuthContext = createContext(null);

// 2. Provider component banao
export const AuthProvider = ({ children }) => {
  // 3. State banao jo check karega ki token localStorage mein hai ya nahi
  const [user, setUser] = useState(() => {
    const token = localStorage.getItem('token');
    if (token) {
      return { token: token, email: localStorage.getItem('userEmail') };
    }
    return null; // User logged-in nahi hai
  });

  // 4. Login function jo state aur localStorage update karega
  const login = (token, email) => {
    localStorage.setItem('token', token);
    localStorage.setItem('userEmail', email);
    setUser({ token, email });
  };

  // 5. Logout function jo state aur localStorage clear karega
  const logout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('userEmail');
    setUser(null);
  };

  // 6. Context ki value (jo poori app ko milegi)
  const value = {
    isAuthenticated: !!user, // true ya false
    userEmail: user?.email,
    userToken: user?.token,
    login,
    logout
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

// 7. Ek custom "hook" (shortcut) banao taaki context ko use karna aasan ho
export const useAuth = () => {
  return useContext(AuthContext);
};