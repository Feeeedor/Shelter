import { useState, useEffect } from 'react';
import { createAnimal, updateAnimal } from '../../api/animals';
import { AnimalDto, AnimalCreateRequest, AnimalStatus } from '../../types';
import toast from 'react-hot-toast';

interface Props {
  show: boolean;
  onClose: () => void;
  onSuccess: () => void;
  animal?: AnimalDto | null;
}

const AnimalFormModal = ({ show, onClose, onSuccess, animal }: Props) => {
  const [form, setForm] = useState<AnimalCreateRequest>({
    name: '', species: 'Собака', breed: '', age: 0, gender: 'Мужской',
    description: '', history: '', behaviorNotes: '', status: 'Готов к знакомству' as AnimalStatus
  });

  useEffect(() => {
    if (animal) {
      setForm({
        name: animal.name,
        species: animal.species,
        breed: animal.breed || '',
        age: animal.age,
        gender: animal.gender,
        description: animal.description || '',
        history: '',
        behaviorNotes: '',
        status: animal.status as AnimalStatus
      });
    } else {
      setForm({
        name: '', species: 'Собака', breed: '', age: 0, gender: 'Мужской',
        description: '', history: '', behaviorNotes: '', status: 'Готов к знакомству' as AnimalStatus
      });
    }
  }, [animal]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      if (animal) {
        await updateAnimal(animal.id, form);
        toast.success('Животное обновлено');
      } else {
        await createAnimal(form);
        toast.success('Животное добавлено');
      }
      onSuccess();
      onClose();
    } catch (error) {
      toast.error('Ошибка сохранения');
    }
  };

  if (!show) return null;

  return (
    <div className="modal-overlay active" onClick={onClose}>
      <div className="modal" onClick={e => e.stopPropagation()}>
        <div className="modal-header">
          <div className="modal-title">{animal ? 'Редактировать' : 'Добавить'} животное</div>
          <button className="modal-close" onClick={onClose}><i className="fas fa-times"></i></button>
        </div>
        <div className="modal-body">
          <form onSubmit={handleSubmit}>
            <div className="form-row">
              <div className="form-group"><label>Кличка</label><input className="form-control" value={form.name} onChange={e => setForm({...form, name: e.target.value})} required /></div>
              <div className="form-group"><label>Вид</label><select className="form-control" value={form.species} onChange={e => setForm({...form, species: e.target.value})}><option>Собака</option><option>Кошка</option><option>Другое</option></select></div>
            </div>
            <div className="form-row">
              <div className="form-group"><label>Порода</label><input className="form-control" value={form.breed} onChange={e => setForm({...form, breed: e.target.value})} /></div>
              <div className="form-group"><label>Возраст</label><input type="number" className="form-control" value={form.age} onChange={e => setForm({...form, age: Number(e.target.value)})} required /></div>
            </div>
            <div className="form-row">
              <div className="form-group"><label>Пол</label><select className="form-control" value={form.gender} onChange={e => setForm({...form, gender: e.target.value})}><option>Мужской</option><option>Женский</option></select></div>
              <div className="form-group"><label>Статус</label>
                <select
                  className="form-control"
                  value={form.status}
                  onChange={e => setForm({...form, status: e.target.value as AnimalStatus})}
                >
                  <option>Готов к знакомству</option>
                  <option>На карантине</option>
                  <option>Зарезервирован</option>
                  <option>Усыновлен</option>
                </select>
              </div>
            </div>
            <div className="form-group"><label>Описание</label><textarea className="form-control" rows={3} value={form.description} onChange={e => setForm({...form, description: e.target.value})} /></div>
            <div className="form-actions"><button type="button" className="btn btn-outline" onClick={onClose}>Отмена</button><button type="submit" className="btn btn-primary">Сохранить</button></div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default AnimalFormModal;