import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { jwtDecode } from 'jwt-decode';

const TokenWrapper = ({ children }) => {
  const navigate = useNavigate();

  useEffect(() => {
    const checkTokens = async () => {
      const accessToken = sessionStorage.getItem('accessToken');
      const refreshToken = sessionStorage.getItem('refreshToken');

      const isAccessTokenValid = (token) => {
        if (!token) return false;
        try {
          const decoded = jwtDecode(token);
          const expiry = decoded.exp * 1000;
          return Date.now() < expiry;
        } catch (e) {
          return false;
        }
      };

      if (!isAccessTokenValid(accessToken)) {
        if (refreshToken) {
          try {
            const res = await fetch('/refresh', {
              method: 'POST',
              headers: { 'Content-Type': 'application/json' },
              body: JSON.stringify({ refreshToken }),
            });
            if (res.ok) {
              const data = await res.json();
              sessionStorage.setItem('accessToken', data.accessToken);
              sessionStorage.setItem('refreshToken', data.refreshToken);
            } else {
              sessionStorage.clear();
              navigate('/login');
            }
          } catch (err) {
            sessionStorage.clear();
            navigate('/login');
          }
        } else {
          sessionStorage.clear();
          navigate('/login');
        }
      }
    };

    checkTokens();
  }, [navigate]);

  return <>{children}</>;
};

export default TokenWrapper;
