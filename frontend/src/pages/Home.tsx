import { Link } from 'react-router-dom';
import { useEffect, useState } from 'react';
import { getAvailableAnimals } from '../api/animals';
import { AnimalDto } from '../types';
import AnimalCard from '../components/client/AnimalCard';

const Home = () => {
  const [featuredAnimals, setFeaturedAnimals] = useState<AnimalDto[]>([]);

  useEffect(() => {
    const loadAnimals = async () => {
      try {
        const animals = await getAvailableAnimals();
        setFeaturedAnimals(animals.slice(0, 4));
      } catch (error) {
        console.error(error);
      }
    };
    loadAnimals();
  }, []);

  return (
    <>
      <div className="hero">
        <h1>Подарите дом тому, кто в нем нуждается</h1>
        <p>В нашем приюте более 100 животных ждут своих хозяев. Кошки, собаки и другие питомцы мечтают обрести любящую семью. Присоединяйтесь к нашему сообществу!</p>
        <div style={{ display: 'flex', gap: 15, justifyContent: 'center' }}>
          <Link to="/animals" className="btn btn-primary btn-lg">Найти питомца</Link>
          <Link to="/help" className="btn btn-secondary btn-lg">Помочь приюту</Link>
        </div>
      </div>

      <div className="main-content">
        <div className="section-header">
          <h2 className="section-title">Наши подопечные</h2>
          <p className="section-subtitle">Каждое животное имеет свою историю и мечтает о доме. Познакомьтесь с теми, кто ищет семью.</p>
        </div>

        <div className="animals-grid">
          {featuredAnimals.map(animal => (
            <AnimalCard key={animal.id} animal={animal} />
          ))}
        </div>

        <div className="text-center">
          <Link to="/animals" className="btn btn-outline">Смотреть всех животных</Link>
        </div>

        <div className="section-header mt-30">
          <h2 className="section-title">Как помочь приюту</h2>
          <p className="section-subtitle">Вы можете поддержать нашу работу разными способами</p>
        </div>

        <div className="dashboard-cards">
          <div className="dashboard-card">
            <div className="dashboard-card-icon"><i className="fas fa-hand-holding-usd"></i></div>
            <div className="dashboard-card-value">Финансово</div>
            <div className="dashboard-card-title">Пожертвования на корм, лечение и содержание животных</div>
          </div>
          <div className="dashboard-card">
            <div className="dashboard-card-icon"><i className="fas fa-box-open"></i></div>
            <div className="dashboard-card-value">Вещами</div>
            <div className="dashboard-card-title">Корм, лекарства, игрушки, подстилки и другие нужные вещи</div>
          </div>
          <div className="dashboard-card">
            <div className="dashboard-card-icon"><i className="fas fa-hands-helping"></i></div>
            <div className="dashboard-card-value">Волонтерством</div>
            <div className="dashboard-card-title">Помощь в уходе за животными, выгуле, социализации</div>
          </div>
          <div className="dashboard-card">
            <div className="dashboard-card-icon"><i className="fas fa-home"></i></div>
            <div className="dashboard-card-value">Взять на передержку</div>
            <div className="dashboard-card-title">Временный дом для животного до нахождения постоянных хозяев</div>
          </div>
        </div>
      </div>
    </>
  );
};

export default Home;