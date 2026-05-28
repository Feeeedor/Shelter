import apiClient from './client';
import { MedicalRecordRequest, MedicalRecordResponse } from '../types';

export const addMedicalRecord = async (data: MedicalRecordRequest): Promise<MedicalRecordResponse> => {
  const response = await apiClient.post<MedicalRecordResponse>('/medical-records', data);
  return response.data;
};

export const getMedicalRecordsByAnimal = async (animalId: number): Promise<MedicalRecordResponse[]> => {
  const response = await apiClient.get<MedicalRecordResponse[]>(`/medical-records/animal/${animalId}`);
  return response.data;
};

export const deleteMedicalRecord = async (id: number): Promise<void> => {
  await apiClient.delete(`/medical-records/${id}`);
};