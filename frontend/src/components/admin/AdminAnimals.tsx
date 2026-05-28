import { useEffect, useState } from 'react';
import { getAvailableAnimals, updateAnimalStatus, deleteAnimal } from '../../api/animals';
import { AnimalDto } from '../../types';
import StatusBadge from '../common/StatusBadge';
import AnimalFormModal from './AnimalFormModal';
import { toast } from 'react-hot-toast';
import { getAllAnimals, updateAnimalStatus, deleteAnimal } from '../../api/animals';
const AdminAnimals = () => {
  const [animals, setAnimals] = useState<AnimalDto[]>([]);
  const [showModal, setShowModal] = useState(false);
  const [editingAnimal, setEditingAnimal] = useState<AnimalDto | null>(null);

  const loadAnimals = async () => {
    try {
      const data = await getAllAnimals(); // вместо getAvailableAnimals
      setAnimals(data);
    } catch (error) {
      toast.error('Ошибка загрузки животных');
    }
  };

  useEffect(() => {
    loadAnimals();
  }, []);

  const handleStatusChange = async (id: number, newStatus: string) => {
    try {
      await updateAnimalStatus(id, newStatus);
      toast.success('Статус изменён');
      loadAnimals();
    } catch (error) {
      toast.error('Ошибка изменения статуса');
    }
  };

  const handleDelete = async (id: number) => {
    if (confirm('Удалить животное?')) {
      try {
        await deleteAnimal(id);
        toast.success('Животное удалено');
        loadAnimals();
      } catch (error) {
        toast.error('Ошибка удаления');
      }
    }
  };

  return (
    <div>
      <div className="page-header">
        <h1 className="page-title">Управление животными</h1>
        <button className="btn btn-primary" onClick={() => { setEditingAnimal(null); setShowModal(true); }}>
          + Добавить животное
        </button>
      </div>

      <div className="table-container">
        <table className="table">
          <thead>
            <tr>
              <th>ID</th><th>Имя</th><th>Вид</th><th>Возраст</th><th>Статус</th><th>Действия</th>
            </tr>
          </thead>
          <tbody>
            {animals.map(animal => (
              <tr key={animal.id}>
                <td>{animal.id}</td>
                <td>{animal.name}</td>
                <td>{animal.species}</td>
                <td>{animal.age}</td>
                <td><StatusBadge status={animal.status} type="animal" /></td>
                <td>
                  <button className="btn btn-sm btn-outline" onClick={() => { setEditingAnimal(animal); setShowModal(true); }}>Ред.</button>
                  <select onChange={(e) => handleStatusChange(animal.id, e.target.value)} value={animal.status} className="form-control" style={{ width: '120px', marginLeft: '5px' }}>
                    <option value="Готов к знакомству">Готов</option>
                    <option value="На карантине">На карантине</option>
                    <option value="На знакомстве">На знакомстве</option>
                    <option value="Зарезервирован">Зарезервирован</option>
                    <option value="Усыновлен">Усыновлен</option>
                  </select>
                  <button className="btn btn-sm btn-danger" onClick={() => handleDelete(animal.id)}>Уд.</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <AnimalFormModal show={showModal} onClose={() => setShowModal(false)} onSuccess={loadAnimals} animal={editingAnimal} />
    </div>
  );
};

export default AdminAnimals;