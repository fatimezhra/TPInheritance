import { Navigate, Outlet } from 'react-router-dom';

const PrivateRoutes = () => {
  // On vérifie si un token ou un utilisateur existe dans le localStorage
  const isAuthenticated = localStorage.getItem('user'); 
  
  return isAuthenticated ? <Outlet /> : <Navigate to="/login" />;
};