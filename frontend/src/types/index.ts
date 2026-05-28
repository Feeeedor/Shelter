// ---------- Enums (согласно бэкенду) ----------
export type AnimalStatus =
  | 'Готов к знакомству'
  | 'На карантине'
  | 'На знакомстве'
  | 'Зарезервирован'
  | 'Усыновлен'
  | 'Передан другому приюту'
  | 'Возвращен хозяину'
  | 'Умер в приюте';

export type ApplicationStatus =
  | 'Новая'
  | 'В обработке'
  | 'Одобрена'
  | 'Отклонена'
  | 'Завершена';

export type ConsultationStatus =
  | 'Запланирована'
  | 'Завершена'
  | 'Отменена';

export type HelpType = 'Денежная' | 'Вещевая' | 'Корм' | 'Волонтерство' | 'Передержка';
export type HelpOfferStatus = 'Новое' | 'Обработано';
export type ProcedureType = 'Вакцинация' | 'Осмотр' | 'Стерилизация' | 'Лечение';
export type UserRole = 'CLIENT' | 'EMPLOYEE' | 'ADMIN';

// ---------- Запросы ----------
export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  fullName: string;
  email: string;
  phone: string;
  password: string;
}

export interface AnimalCreateRequest {
  name: string;
  species: string;
  breed?: string;
  age: number;
  gender: string;
  description?: string;
  history?: string;
  behaviorNotes?: string;
  status: AnimalStatus;
}

export interface AnimalStatusRequest {
  status: AnimalStatus;
}

export interface ApplicationRequest {
  clientId: number;
  animalId?: number | null;
  type: string; // "Adoption" | "Transfer" | "Help"
  comment?: string;
}

export interface ConsultationRequest {
  clientId: number;
  animalId?: number | null;
  date: string;   // LocalDate ISO
  time: string;   // LocalTime ISO (HH:MM:SS)
  purpose: string;
  notes?: string;
}

export interface HelpOfferRequest {
  clientId: number;
  type: HelpType;
  description?: string;
}

export interface MedicalRecordRequest {
  animalId: number;
  date: string;
  procedureType: ProcedureType;
  veterinarian: string;
  description?: string;
  cost?: number;
}

// ---------- Ответы ----------
export interface AnimalDto {
  id: number;
  name: string;
  species: string;
  breed: string | null;
  age: number;
  gender: string;
  description: string | null;
  status: AnimalStatus;
  admissionDate: string; // LocalDate
}

export interface ApplicationResponse {
  id: number;
  clientName: string;
  animalName: string | null;
  type: string;
  status: ApplicationStatus;
  submissionDate: string;
  reviewDate: string | null;
  comment: string | null;
}

export interface ConsultationResponse {
  id: number;
  clientName: string;
  animalName: string | null;
  date: string;
  time: string;
  purpose: string;
  status: ConsultationStatus;
  notes: string | null;
}

export interface MedicalRecordResponse {
  id: number;
  animalId: number;
  animalName: string;
  date: string;
  procedureType: ProcedureType;
  veterinarian: string;
  description: string | null;
  cost: number | null;
}

export interface HelpOfferResponse {
  id: number;
  clientName: string;
  type: HelpType;
  description: string | null;
  status: HelpOfferStatus;
  offerDate: string;
}

export interface NotificationResponse {
  id: number;
  clientName: string;
  type: string;
  content: string;
  status: string;
  createdAt: string;
  sentAt: string | null;
}

export interface AuthResponse {
  token: string;
  userId: number;
  email: string;
  fullName: string;
  role: UserRole;
}

// Пользователь для контекста (храним расширенную информацию)
export interface User {
  id: number;
  fullName: string;
  email: string;
  phone: string;
  address?: string;
  role: UserRole;
}