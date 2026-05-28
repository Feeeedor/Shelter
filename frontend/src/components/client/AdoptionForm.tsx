import { useState, useContext } from 'react';
import { AnimalDto } from '../../types';
import { createApplication } from '../../api/applications';
import { AuthContext } from '../../context/AuthContext';
import toast from 'react-hot-toast';

interface Props {
  animal: AnimalDto;
  onClose: () => void;
  onSuccess: () => void;
}

const AdoptionForm = ({ animal, onClose, onSuccess }: Props) => {
  const { user } = useContext(AuthContext);
  const [comment, setComment] = useState('');

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!user) {
      toast.error('Войдите в систему');
      return;
    }
    try {
      await createApplication({
        clientId: user.id,
        animalId: animal.id,
        type: 'Усыновление',
        comment
      });
      toast.success('Заявка отправлена');
      onSuccess();
      onClose();
    } catch (error) {
      toast.error('Ошибка отправки');
    }
  };

  return (
    <div className="modal-overlay active" onClick={onClose}>
      <div className="modal" onClick={e => e.stopPropagation()}>
        <div className="modal-header">
          <div className="modal-title">Заявка на усыновление {animal.name}</div>
          <button className="modal-close" onClick={onClose}><i className="fas fa-times"></i></button>
        </div>
        <div className="modal-body">
          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label>Ваш комментарий</label>
              <textarea className="form-control" rows={4} value={comment} onChange={e => setComment(e.target.value)} placeholder="Расскажите о себе, условиях содержания..." required />
            </div>
            <div className="form-actions">
              <button type="button" className="btn btn-outline" onClick={onClose}>Отмена</button>
              <button type="submit" className="btn btn-primary">Отправить</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default AdoptionForm;