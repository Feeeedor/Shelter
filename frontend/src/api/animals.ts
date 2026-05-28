import apiClient from './client';
import { AnimalDto, AnimalCreateRequest, AnimalStatusRequest } from '../types';

export const getAvailableAnimals = async (): Promise<AnimalDto[]> => {
  const response = await apiClient.get<AnimalDto[]>('/animals/public/list');
  return response.data;
};

export const getAnimalById = async (id: number): Promise<AnimalDto> => {
  const response = await apiClient.get<AnimalDto>(`/animals/public/${id}`);
  return response.data;
};

// Админские методы
export const createAnimal = async (data: AnimalCreateRequest): Promise<AnimalDto> => {
  const response = await apiClient.post<AnimalDto>('/animals/admin', data);
  return response.data;
};

export const updateAnimal = async (id: number, data: AnimalCreateRequest): Promise<AnimalDto> => {
  const response = await apiClient.put<AnimalDto>(`/animals/admin/${id}`, data);
  return response.data;
};

export const updateAnimalStatus = async (id: number, status: string): Promise<AnimalDto> => {
  const response = await apiClient.patch<AnimalDto>(`/animals/admin/${id}/status`, { status });
  return response.data;
};

export const deleteAnimal = async (id: number): Promise<void> => {
  await apiClient.delete(`/animals/admin/${id}`);
};

export const getAllAnimals = async (): Promise<AnimalDto[]> => {
  const response = await apiClient.get<AnimalDto[]>('/animals/admin/list');
  return response.data;
};