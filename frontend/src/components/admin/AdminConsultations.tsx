import { useEffect, useState } from 'react';
import { getClientConsultations, completeConsultation } from '../../api/consultations';
import { ConsultationResponse } from '../../types';
import StatusBadge from '../common/StatusBadge';
import toast from 'react-hot-toast';

const AdminConsultations = () => {
  const [consultations, setConsultations] = useState<ConsultationResponse[]>([]);

  const loadData = async () => {
    try {
      const data = await getClientConsultations(1); // временно
      setConsultations(data);
    } catch (error) {
      toast.error('Ошибка загрузки');
    }
  };

  useEffect(() => {
    loadData();
  }, []);

  const handleComplete = async (id: number) => {
    try {
      await completeConsultation(id);
      toast.success('Консультация завершена');
      loadData();
    } catch (error) {
      toast.error('Ошибка');
    }
  };

  return (
    <div>
      <h1 className="page-title">Консультации</h1>
      <div className="table-container">
        <table className="table">
          <thead><tr><th>ID</th><th>Клиент</th><th>Дата</th><th>Время</th><th>Статус</th><th>Действие</th></tr></thead>
          <tbody>
            {consultations.map(cons => (
              <tr key={cons.id}>
                <td>{cons.id}</td>
                <td>{cons.clientName}</td>
                <td>{cons.date}</td>
                <td>{cons.time}</td>
                <td><StatusBadge status={cons.status} type="consultation" /></td>
                <td>
                  {cons.status === 'Запланирована' && (
                    <button className="btn btn-sm btn-primary" onClick={() => handleComplete(cons.id)}>Завершить</button>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default AdminConsultations;