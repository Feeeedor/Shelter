interface Props {
  status: string;
  type: 'animal' | 'application' | 'consultation';
}

const StatusBadge = ({ status, type }: Props) => {
  let statusClass = '';

  // Маппинг статусов для животных (русские)
  if (type === 'animal') {
    switch (status) {
      case 'Готов к знакомству': statusClass = 'status-ready'; break;
      case 'На карантине': statusClass = 'status-on-quarantine'; break;
      case 'На знакомстве': statusClass = 'status-in-progress'; break;
      case 'Зарезервирован': statusClass = 'status-reserved'; break;
      case 'Усыновлен': statusClass = 'status-adopted'; break;
      default: statusClass = 'status-new';
    }
  } else if (type === 'application') {
    switch (status) {
      case 'Новая': statusClass = 'status-new'; break;
      case 'В обработке': statusClass = 'status-in-progress'; break;
      case 'Одобрена': statusClass = 'status-approved'; break;
      case 'Отклонена': statusClass = 'status-rejected'; break;
      case 'Завершена': statusClass = 'status-completed'; break;
      default: statusClass = 'status-new';
    }
  } else if (type === 'consultation') {
    switch (status) {
      case 'Запланирована': statusClass = 'status-in-progress'; break;
      case 'Завершена': statusClass = 'status-completed'; break;
      case 'Отменена': statusClass = 'status-rejected'; break;
      default: statusClass = 'status-new';
    }
  }

  return <span className={`status-badge ${statusClass}`}>{status}</span>;
};

export default StatusBadge;