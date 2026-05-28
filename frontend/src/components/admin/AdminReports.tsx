import { useState } from 'react';
import { exportAdoptionsCsv } from '../../api/reports';
import toast from 'react-hot-toast';

const AdminReports = () => {
  const [from, setFrom] = useState('');
  const [to, setTo] = useState('');

  const handleExport = async () => {
    if (!from || !to) {
      toast.error('Выберите период');
      return;
    }
    try {
      const blob = await exportAdoptionsCsv(from, to);
      const url = window.URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = `adoptions_${from}_${to}.csv`;
      a.click();
      window.URL.revokeObjectURL(url);
      toast.success('Отчёт скачан');
    } catch (error) {
      toast.error('Ошибка экспорта');
    }
  };

  return (
    <div>
      <h1 className="page-title">Отчёты по усыновлениям</h1>
      <div className="form-row">
        <div className="form-group">
          <label>Дата с</label>
          <input type="date" className="form-control" value={from} onChange={e => setFrom(e.target.value)} />
        </div>
        <div className="form-group">
          <label>Дата по</label>
          <input type="date" className="form-control" value={to} onChange={e => setTo(e.target.value)} />
        </div>
      </div>
      <button className="btn btn-primary" onClick={handleExport}>Экспортировать CSV</button>
    </div>
  );
};

export default AdminReports;