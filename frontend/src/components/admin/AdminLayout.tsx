import { Outlet, NavLink } from 'react-router-dom';
import { FaDog, FaUsers, FaFileAlt, FaCalendarAlt, FaNotesMedical, FaChartBar } from 'react-icons/fa';

const AdminLayout = () => {
  return (
    <div style={{ display: 'flex', minHeight: 'calc(100vh - 80px)' }}>
      <aside className="sidebar">
        <nav>
          <NavLink to="/admin/animals" className="nav-item">
            <FaDog className="nav-icon" /> <span>Животные</span>
          </NavLink>
          <NavLink to="/admin/applications" className="nav-item">
            <FaFileAlt className="nav-icon" /> <span>Заявки</span>
          </NavLink>
          <NavLink to="/admin/consultations" className="nav-item">
            <FaCalendarAlt className="nav-icon" /> <span>Консультации</span>
          </NavLink>
          <NavLink to="/admin/medical-records" className="nav-item">
            <FaNotesMedical className="nav-icon" /> <span>Медкарты</span>
          </NavLink>
          <NavLink to="/admin/clients" className="nav-item">
            <FaUsers className="nav-icon" /> <span>Клиенты</span>
          </NavLink>
          <NavLink to="/admin/reports" className="nav-item">
            <FaChartBar className="nav-icon" /> <span>Отчёты</span>
          </NavLink>
        </nav>
      </aside>
      <main className="admin-content" style={{ flex: 1, padding: '30px' }}>
        <Outlet />
      </main>
    </div>
  );
};

export default AdminLayout;