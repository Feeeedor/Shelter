import React, { createContext, useState, useEffect, type ReactNode } from 'react';
import { login as apiLogin, register as apiRegister } from '../api/auth';
import type { User, AuthResponse } from '../types';
import { jwtDecode } from 'jwt-decode';

interface DecodedToken {
  sub: string;
  id: number;
  role: string;
  iat: number;
  exp: number;
}

interface AuthContextType {
  user: User | null;
  login: (email: string, password: string) => Promise<void>;
  register: (data: any) => Promise<void>;
  logout: () => void;
  loading: boolean;
}

export const AuthContext = createContext<AuthContextType>({} as AuthContextType);

export const AuthProvider: React.FC<{ children: ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<User | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = localStorage.getItem('accessToken');
    if (token) {
      try {
        const decoded = jwtDecode<DecodedToken>(token);
        const storedUser = localStorage.getItem('user');
        if (storedUser) {
          setUser(JSON.parse(storedUser));
        } else {
          setUser({
            id: decoded.id,
            fullName: decoded.sub,
            email: decoded.sub,
            phone: '',
            role: decoded.role as any,
          });
        }
      } catch (e) {
        localStorage.removeItem('accessToken');
      }
    }
    setLoading(false);
  }, []);

  const login = async (email: string, password: string) => {
    const response: AuthResponse = await apiLogin({ email, password });
    localStorage.setItem('accessToken', response.token);
    const userObj: User = {
      id: response.userId || 0,
      fullName: response.fullName,
      email: response.email,
      phone: '',
      role: response.role,
    };
    localStorage.setItem('user', JSON.stringify(userObj));
    setUser(userObj);
  };

  const register = async (data: any) => {
    const response: AuthResponse = await apiRegister(data);
    localStorage.setItem('accessToken', response.token);
    const userObj: User = {
      id: response.userId || 0,
      fullName: response.fullName,
      email: response.email,
      phone: data.phone,
      role: response.role,
    };
    localStorage.setItem('user', JSON.stringify(userObj));
    setUser(userObj);
  };

  const logout = () => {
    localStorage.removeItem('accessToken');
    localStorage.removeItem('user');
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout, loading }}>
      {children}
    </AuthContext.Provider>
  );
};