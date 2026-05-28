import { useContext, useEffect, useState } from 'react';
import { AuthContext } from '../../context/AuthContext';
import { getClientApplications } from '../../api/applications';
import { getClientConsultations } from '../../api/consultations';
import { ApplicationResponse, ConsultationResponse } from '../../types';
import StatusBadge from '../common/StatusBadge';
import toast from 'react-hot-toast';

const Profile = () => {
  const { user } = useContext(AuthContext);
  const [applications, setApplications] = useState<ApplicationResponse[]>([]);
  const [consultations, setConsultations] = useState<ConsultationResponse[]>([]);

  useEffect(() => {
    if (user) {
      loadApplications();
      loadConsultations();
    }
  }, [user]);

  const loadApplications = async () => {
    try {
      const data = await getClientApplications(user!.id);
      setApplications(data);
    } catch (error) {
      toast.error('Ошибка загрузки заявок');
    }
  };

  const loadConsultations = async () => {
    try {
      const data = await getClientConsultations(user!.id);
      setConsultations(data);
    } catch (error) {
      toast.error('Ошибка загрузки консультаций');
    }
  };

  return (
    <div className="main-content">
      <div className="profile-header">
        <div className="profile-info">
          <div className="profile-avatar">{user?.fullName?.charAt(0)}</div>
          <div>
            <div className="profile-name">{user?.fullName}</div>
            <div className="profile-email">{user?.email}</div>
          </div>
        </div>
      </div>

      <div className="section-header">
        <h2 className="section-title">Мои заявки на усыновление</h2>
      </div>
      <div className="table-container">
        <table className="table">
          <thead><tr><th>Дата</th><th>Животное</th><th>Статус</th></tr></thead>
          <tbody>
            {applications.map(app => (
              <tr key={app.id}>
                <td>{app.submissionDate}</td>
                <td>{app.animalName || 'Не указано'}</td>
                <td><StatusBadge status={app.status} type="application" /></td>
              </tr>
            ))}
            {applications.length === 0 && <tr><td colSpan={3} className="text-center">Нет заявок</td></tr>}
          </tbody>
        </table>
      </div>

      <div className="section-header">
        <h2 className="section-title">Мои консультации</h2>
      </div>
      <div className="table-container">
        <table className="table">
          <thead><tr><th>Дата</th><th>Время</th><th>Цель</th><th>Статус</th></tr></thead>
          <tbody>
            {consultations.map(cons => (
              <tr key={cons.id}>
                <td>{cons.date}</td>
                <td>{cons.time}</td>
                <td>{cons.purpose}</td>
                <td><StatusBadge status={cons.status} type="consultation" /></td>
              </tr>
            ))}
            {consultations.length === 0 && <tr><td colSpan={4} className="text-center">Нет консультаций</td></tr>}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default Profile;