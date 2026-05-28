import { useEffect, useState } from 'react';
import { getMedicalRecordsByAnimal, addMedicalRecord } from '../../api/medicalRecords';
import { getAvailableAnimals } from '../../api/animals';
import { MedicalRecordResponse, AnimalDto } from '../../types';
import toast from 'react-hot-toast';
import { ProcedureType } from '../../types';
const AdminMedicalRecords = () => {
  const [animals, setAnimals] = useState<AnimalDto[]>([]);
  const [selectedAnimal, setSelectedAnimal] = useState<number | null>(null);
  const [records, setRecords] = useState<MedicalRecordResponse[]>([]);
  const [showForm, setShowForm] = useState(false);
  const [form, setForm] = useState({ date: '', procedureType: 'Осмотр', veterinarian: '', description: '', cost: 0 });

  useEffect(() => {
    getAvailableAnimals().then(setAnimals).catch(console.error);
  }, []);

  useEffect(() => {
    if (selectedAnimal) {
      getMedicalRecordsByAnimal(selectedAnimal).then(setRecords).catch(console.error);
    }
  }, [selectedAnimal]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedAnimal) return;
    try {
      await addMedicalRecord({
        animalId: selectedAnimal,
        date: form.date,
        procedureType: form.procedureType as ProcedureType, // приведение типа
        veterinarian: form.veterinarian,
        description: form.description,
        cost: Number(form.cost)
      });
      toast.success('Запись добавлена');
      setShowForm(false);
      const updated = await getMedicalRecordsByAnimal(selectedAnimal);
      setRecords(updated);
    } catch (error) {
      toast.error('Ошибка');
    }
  };

  return (
    <div>
      <h1 className="page-title">Медицинские карты</h1>
      <div className="form-group">
        <label>Выберите животное</label>
        <select className="form-control" value={selectedAnimal || ''} onChange={e => setSelectedAnimal(Number(e.target.value))}>
          <option value="">-- Выбрать --</option>
          {animals.map(a => <option key={a.id} value={a.id}>{a.name}</option>)}
        </select>
      </div>
      {selectedAnimal && (
        <>
          <button className="btn btn-primary mb-20" onClick={() => setShowForm(true)}>+ Добавить запись</button>
          <div className="table-container">
            <table className="table">
              <thead><tr><th>Дата</th><th>Процедура</th><th>Ветеринар</th><th>Описание</th></tr></thead>
              <tbody>
                {records.map(r => (
                  <tr key={r.id}>
                    <td>{r.date}</td>
                    <td>{r.procedureType}</td>
                    <td>{r.veterinarian}</td>
                    <td>{r.description}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </>
      )}
      {showForm && (
        <div className="modal-overlay active" onClick={() => setShowForm(false)}>
          <div className="modal" onClick={e => e.stopPropagation()}>
            <div className="modal-header">Новая запись</div>
            <div className="modal-body">
              <form onSubmit={handleSubmit}>
                <input type="date" className="form-control mb-20" value={form.date} onChange={e => setForm({...form, date: e.target.value})} required />
                <select className="form-control mb-20" value={form.procedureType} onChange={e => setForm({...form, procedureType: e.target.value})}>
                  <option>Вакцинация</option><option>Осмотр</option><option>Стерилизация</option><option>Лечение</option>
                </select>
                <input type="text" placeholder="Ветеринар" className="form-control mb-20" value={form.veterinarian} onChange={e => setForm({...form, veterinarian: e.target.value})} required />
                <textarea placeholder="Описание" className="form-control mb-20" value={form.description} onChange={e => setForm({...form, description: e.target.value})} />
                <input type="number" placeholder="Стоимость" className="form-control mb-20" value={form.cost} onChange={e => setForm({...form, cost: Number(e.target.value)})} />
                <div className="form-actions">
                  <button type="button" className="btn btn-outline" onClick={() => setShowForm(false)}>Отмена</button>
                  <button type="submit" className="btn btn-primary">Сохранить</button>
                </div>
              </form>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default AdminMedicalRecords;