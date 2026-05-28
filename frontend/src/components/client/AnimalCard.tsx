import { useContext } from 'react';
import { AnimalDto } from '../../types';
import StatusBadge from '../common/StatusBadge';
import { AuthContext } from '../../context/AuthContext';

interface Props {
  animal: AnimalDto;
  onView?: (id: number) => void;
  onAdopt?: (id: number) => void;
  onFavorite?: (id: number) => void;
}

const AnimalCard = ({ animal, onView, onAdopt, onFavorite }: Props) => {
  const { user } = useContext(AuthContext);
  let animalIcon = 'fa-paw';
  if (animal.species === 'Собака') animalIcon = 'fa-dog';
  if (animal.species === 'Кошка') animalIcon = 'fa-cat';

  return (
    <div className="animal-card">
      <div className="animal-image">
        <i className={`fas ${animalIcon}`}></i>
      </div>
      <div className="animal-info">
        <div className="animal-name">{animal.name}</div>
        <div className="animal-details">
          <span><i className={`fas ${animalIcon}`}></i> {animal.species}</span>
          <span><i className={`fas fa-${animal.gender === 'Мужской' ? 'mars' : 'venus'}`}></i> {animal.gender}</span>
          <span><i className="fas fa-birthday-cake"></i> {animal.age} лет</span>
        </div>
        <StatusBadge status={animal.status} type="animal" />
        <p className="animal-description">{animal.description?.substring(0, 100)}...</p>
        <div style={{ display: 'flex', gap: 10 }}>
          <button className="btn btn-outline btn-sm" onClick={() => onView?.(animal.id)}>
            <i className="fas fa-eye"></i> Подробнее
          </button>
          {animal.status === 'Готов к знакомству' && (
            <button className="btn btn-primary btn-sm" onClick={() => onAdopt?.(animal.id)}>
              <i className="fas fa-heart"></i> Забрать домой
            </button>
          )}
          {user && (
            <button className="btn btn-outline btn-sm" onClick={() => onFavorite?.(animal.id)}>
              <i className="fas fa-star"></i>
            </button>
          )}
        </div>
      </div>
    </div>
  );
};

export default AnimalCard;