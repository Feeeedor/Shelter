import apiClient from './client';

export const downloadContract = async (applicationId: number): Promise<Blob> => {
  const response = await apiClient.get(`/contract/${applicationId}`, {
    responseType: 'blob'
  });
  return response.data;
};