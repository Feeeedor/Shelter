import { useEffect, useState } from 'react';
import { getAvailableAnimals } from '../../api/animals';
import { AnimalDto } from '../../types';
import AnimalCard from './AnimalCard';
import AnimalDetailModal from './AnimalDetailModal';
import AdoptionForm from './AdoptionForm';
import toast from 'react-hot-toast';

const AnimalCatalog = () => {
  const [animals, setAnimals] = useState<AnimalDto[]>([]);
  const [filtered, setFiltered] = useState<AnimalDto[]>([]);
  const [species, setSpecies] = useState('');
  const [ageFrom, setAgeFrom] = useState('');
  const [ageTo, setAgeTo] = useState('');
  const [selectedAnimal, setSelectedAnimal] = useState<AnimalDto | null>(null);
  const [showAdoption, setShowAdoption] = useState<AnimalDto | null>(null);

  useEffect(() => {
    loadAnimals();
  }, []);

  const loadAnimals = async () => {
    try {
      const data = await getAvailableAnimals();
      setAnimals(data);
      setFiltered(data);
    } catch (error) {
      toast.error('Ошибка загрузки животных');
    }
  };

  const applyFilters = () => {
    let result = [...animals];
    if (species) result = result.filter(a => a.species === species);
    if (ageFrom) result = result.filter(a => a.age >= parseInt(ageFrom));
    if (ageTo) result = result.filter(a => a.age <= parseInt(ageTo));
    setFiltered(result);
  };

  const resetFilters = () => {
    setSpecies('');
    setAgeFrom('');
    setAgeTo('');
    setFiltered(animals);
  };

  return (
    <div className="main-content">
      <div className="section-header">
        <h2 className="section-title">Наши питомцы</h2>
        <p className="section-subtitle">Познакомьтесь с животными, которые ищут дом. Используйте фильтры для поиска подходящего питомца.</p>
      </div>

      <div className="filters mb-30">
        <div className="filters-header">
          <div className="filters-title">Поиск питомца</div>
          <button className="btn btn-sm btn-outline" onClick={resetFilters}>Сбросить фильтры</button>
        </div>
        <div className="filters-grid">
          <div className="filter-group">
            <label className="filter-label">Вид</label>
            <select className="form-control" value={species} onChange={e => setSpecies(e.target.value)}>
              <option value="">Все виды</option>
              <option value="Собака">Собаки</option>
              <option value="Кошка">Кошки</option>
              <option value="Другое">Другие</option>
            </select>
          </div>
          <div className="filter-group">
            <label className="filter-label">Возраст от</label>
            <input type="number" className="form-control" value={ageFrom} onChange={e => setAgeFrom(e.target.value)} />
          </div>
          <div className="filter-group">
            <label className="filter-label">Возраст до</label>
            <input type="number" className="form-control" value={ageTo} onChange={e => setAgeTo(e.target.value)} />
          </div>
          <div className="filter-group">
            <button className="btn btn-primary" onClick={applyFilters}>Применить</button>
          </div>
        </div>
      </div>

      <div className="animals-grid">
        {filtered.map(animal => (
          <AnimalCard
            key={animal.id}
            animal={animal}
            onView={(id) => {
              const animal = animals.find(a => a.id === id);
              if (animal) setSelectedAnimal(animal);
            }}
            onAdopt={(id) => {
              const animal = animals.find(a => a.id === id);
              if (animal) setShowAdoption(animal);
            }}
          />
        ))}
      </div>

      {selectedAnimal && (
        <AnimalDetailModal animal={selectedAnimal} onClose={() => setSelectedAnimal(null)} onAdopt={setShowAdoption} />
      )}
      {showAdoption && (
        <AdoptionForm animal={showAdoption} onClose={() => setShowAdoption(null)} onSuccess={loadAnimals} />
      )}
    </div>
  );
};

export default AnimalCatalog;