import { useEffect, useState } from 'react';
import { getClientApplications, updateApplicationStatus } from '../../api/applications';
import { getAvailableAnimals } from '../../api/animals';
import { ApplicationResponse, AnimalDto } from '../../types';
import StatusBadge from '../common/StatusBadge';
import toast from 'react-hot-toast';

const AdminApplications = () => {
  const [applications, setApplications] = useState<ApplicationResponse[]>([]);
  const [animals, setAnimals] = useState<AnimalDto[]>([]);

  const loadData = async () => {
    try {
      // Для админа нужен эндпоинт всех заявок. Пока используем заглушку.
      // Временно загружаем для клиента 1 (потом заменить на /admin/list)
      const apps = await getClientApplications(1);
      setApplications(apps);
      const allAnimals = await getAvailableAnimals();
      setAnimals(allAnimals);
    } catch (error) {
      toast.error('Ошибка загрузки');
    }
  };

  useEffect(() => {
    loadData();
  }, []);

  const handleStatus = async (id: number, newStatus: string) => {
    try {
      await updateApplicationStatus(id, newStatus);
      toast.success('Статус обновлён');
      loadData();
    } catch (error) {
      toast.error('Ошибка');
    }
  };

  return (
    <div>
      <h1 className="page-title">Заявки</h1>
      <div className="table-container">
        <table className="table">
          <thead><tr><th>ID</th><th>Клиент</th><th>Животное</th><th>Статус</th><th>Действия</th></tr></thead>
          <tbody>
            {applications.map(app => (
              <tr key={app.id}>
                <td>{app.id}</td>
                <td>{app.clientName}</td>
                <td>{app.animalName || '-'}</td>
                <td><StatusBadge status={app.status} type="application" /></td>
                <td>
                  <select onChange={e => handleStatus(app.id, e.target.value)} className="form-control" style={{ width: 130 }}>
                    <option value="Новая">Новая</option>
                    <option value="В обработке">В обработке</option>
                    <option value="Одобрена">Одобрена</option>
                    <option value="Отклонена">Отклонена</option>
                    <option value="Завершена">Завершена</option>
                  </select>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default AdminApplications;