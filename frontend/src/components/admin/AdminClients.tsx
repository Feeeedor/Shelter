import { useEffect, useState } from 'react';
import apiClient from '../../api/client';
import toast from 'react-hot-toast';

interface Client {
  id: number;
  fullName: string;
  email: string;
  phone: string;
  address?: string;
}

const AdminClients = () => {
  const [clients, setClients] = useState<Client[]>([]);

  useEffect(() => {
    const load = async () => {
      try {
        const res = await apiClient.get('/users'); // предполагаемый эндпоинт
        setClients(res.data);
      } catch (error) {
        toast.error('Ошибка загрузки клиентов');
      }
    };
    load();
  }, []);

  return (
    <div>
      <h1 className="page-title">Клиенты</h1>
      <div className="table-container">
        <table className="table">
          <thead><tr><th>ID</th><th>ФИО</th><th>Email</th><th>Телефон</th><th>Адрес</th></tr></thead>
          <tbody>
            {clients.map(c => (
              <tr key={c.id}>
                <td>{c.id}</td><td>{c.fullName}</td><td>{c.email}</td><td>{c.phone}</td><td>{c.address || '-'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default AdminClients;