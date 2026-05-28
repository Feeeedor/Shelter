import { useContext } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { AuthContext } from '../../context/AuthContext';

const Header = () => {
  const { user, logout } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <header className="header">
      <Link to="/" className="logo">
        <div className="logo-icon"><i className="fas fa-paw"></i></div>
        <div className="logo-text">
          <h1>Приют "Добрые руки"</h1>
          <p>Помогаем животным обрести дом</p>
        </div>
      </Link>

      <nav className="nav">
        <Link to="/animals" className="nav-link">Найти питомца</Link>
        <Link to="/help" className="nav-link">Помочь приюту</Link>
        <Link to="/consultation" className="nav-link">Консультация</Link>
        <Link to="/about" className="nav-link">О приюте</Link>
      </nav>

      <div className="auth-buttons">
        {!user ? (
          <>
            <Link to="/login" className="btn btn-outline">Войти</Link>
            <Link to="/register" className="btn btn-primary">Регистрация</Link>
          </>
        ) : (
          <>
            <Link to="/profile" className="btn btn-outline">Личный кабинет</Link>
            {user.role !== 'CLIENT' && (
              <Link to="/admin" className="btn btn-secondary">Панель управления</Link>
            )}
            <button onClick={handleLogout} className="btn btn-primary">Выйти</button>
          </>
        )}
      </div>
    </header>
  );
};

export default Header;