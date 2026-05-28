import { AnimalDto } from '../../types';
import StatusBadge from '../common/StatusBadge';

interface Props {
  animal: AnimalDto;
  onClose: () => void;
  onAdopt: (animal: AnimalDto) => void;
}

const AnimalDetailModal = ({ animal, onClose, onAdopt }: Props) => {
  return (
    <div className="modal-overlay active" onClick={onClose}>
      <div className="modal" onClick={e => e.stopPropagation()}>
        <div className="modal-header">
          <div className="modal-title">{animal.name}</div>
          <button className="modal-close" onClick={onClose}><i className="fas fa-times"></i></button>
        </div>
        <div className="modal-body">
          <p><strong>Вид:</strong> {animal.species}</p>
          <p><strong>Порода:</strong> {animal.breed || '—'}</p>
          <p><strong>Возраст:</strong> {animal.age} лет</p>
          <p><strong>Пол:</strong> {animal.gender}</p>
          <p><strong>Статус:</strong> <StatusBadge status={animal.status} type="animal" /></p>
          <p><strong>Описание:</strong> {animal.description}</p>
          {animal.status === 'Готов к знакомству' && (
            <button className="btn btn-primary" onClick={() => onAdopt(animal)}>Подать заявку</button>
          )}
        </div>
      </div>
    </div>
  );
};

export default AnimalDetailModal;