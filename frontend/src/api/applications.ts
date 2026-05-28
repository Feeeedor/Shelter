import apiClient from './client';
import { ApplicationRequest, ApplicationResponse } from '../types';

export const createApplication = async (data: ApplicationRequest): Promise<ApplicationResponse> => {
  const response = await apiClient.post<ApplicationResponse>('/applications', data);
  return response.data;
};

export const getClientApplications = async (clientId: number): Promise<ApplicationResponse[]> => {
  const response = await apiClient.get<ApplicationResponse[]>(`/applications/client/${clientId}`);
  return response.data;
};

export const updateApplicationStatus = async (id: number, status: string): Promise<ApplicationResponse> => {
  const response = await apiClient.patch<ApplicationResponse>(`/applications/${id}/status`, null, {
    params: { status }
  });
  return response.data;
};