import { Navigate } from 'react-router-dom';
import { useContext } from 'react';
import { AuthContext } from '../../context/AuthContext';

interface Props {
  children: React.ReactElement;
  roles?: string[];
}

const ProtectedRoute = ({ children, roles }: Props) => {
  const { user, loading } = useContext(AuthContext);
  if (loading) return <div>Загрузка...</div>;
  if (!user) return <Navigate to="/login" />;
  if (roles && !roles.includes(user.role)) return <Navigate to="/" />;
  return children;
};

export default ProtectedRoute;