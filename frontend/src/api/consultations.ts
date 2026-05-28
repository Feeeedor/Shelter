import apiClient from './client';
import { ConsultationRequest, ConsultationResponse } from '../types';

export const scheduleConsultation = async (data: ConsultationRequest): Promise<ConsultationResponse> => {
  const response = await apiClient.post<ConsultationResponse>('/consultations', data);
  return response.data;
};

export const getClientConsultations = async (clientId: number): Promise<ConsultationResponse[]> => {
  const response = await apiClient.get<ConsultationResponse[]>(`/consultations/client/${clientId}`);
  return response.data;
};

export const getConsultationsByDate = async (date: string): Promise<ConsultationResponse[]> => {
  const response = await apiClient.get<ConsultationResponse[]>(`/consultations/date/${date}`);
  return response.data;
};

export const completeConsultation = async (id: number): Promise<ConsultationResponse> => {
  const response = await apiClient.patch<ConsultationResponse>(`/consultations/${id}/complete`);
  return response.data;
};