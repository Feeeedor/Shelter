import { Link } from 'react-router-dom';

const NotFound = () => {
  return (
    <div className="main-content text-center">
      <div className="empty-state">
        <div className="empty-icon"><i className="fas fa-exclamation-circle"></i></div>
        <div className="empty-title">Страница не найдена</div>
        <div className="empty-text">Запрошенная страница не существует.</div>
        <Link to="/" className="btn btn-primary">Вернуться на главную</Link>
      </div>
    </div>
  );
};

export default NotFound;