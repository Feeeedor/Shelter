const Footer = () => {
  return (
    <footer className="footer">
      <div className="footer-content">
        <div className="footer-section">
          <h3>Приют "Добрые руки"</h3>
          <p>Мы помогаем животным обрести дом с 2010 года. За это время мы нашли семьи для более чем 5000 животных.</p>
          <p>Наш приют существует благодаря пожертвованиям и помощи волонтеров.</p>
        </div>

        <div className="footer-section">
          <h3>Контакты</h3>
          <ul className="footer-links">
            <li><i className="fas fa-map-marker-alt" style={{ marginRight: 10 }}></i> Москва, ул. Добрая, д. 15</li>
            <li><i className="fas fa-phone" style={{ marginRight: 10 }}></i> +7 (495) 123-45-67</li>
            <li><i className="fas fa-envelope" style={{ marginRight: 10 }}></i> info@shelter.ru</li>
            <li><i className="fas fa-clock" style={{ marginRight: 10 }}></i> Ежедневно 10:00-18:00</li>
          </ul>
        </div>

        <div className="footer-section">
          <h3>Быстрые ссылки</h3>
          <ul className="footer-links">
            <li><a href="/animals" className="footer-link">Найти питомца</a></li>
            <li><a href="/help" className="footer-link">Помочь приюту</a></li>
            <li><a href="/consultation" className="footer-link">Консультация</a></li>
            <li><a href="/about" className="footer-link">О приюте</a></li>
          </ul>
        </div>

        <div className="footer-section">
          <h3>Поддержать приют</h3>
          <p>Вы можете помочь нам финансово или стать волонтером.</p>
          <p>Реквизиты для пожертвований:</p>
          <p>Банк: Тинькофф<br />Счет: 1234 5678 9012 3456<br />Получатель: Благотворительный фонд "Добрые руки"</p>
        </div>
      </div>

      <div className="footer-bottom">
        <p>© 2024 Приют для животных "Добрые руки". Все права защищены.</p>
        <p>Сайт является демонстрационной версией системы автоматизации приюта.</p>
      </div>
    </footer>
  );
};

export default Footer;