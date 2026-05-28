import apiClient from './client';

export const exportAdoptionsCsv = async (from: string, to: string): Promise<Blob> => {
  const response = await apiClient.get('/reports/adoptions', {
    params: { from, to },
    responseType: 'blob'
  });
  return response.data;
};