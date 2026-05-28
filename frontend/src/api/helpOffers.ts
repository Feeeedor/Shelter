import apiClient from './client';
import { HelpOfferRequest, HelpOfferResponse } from '../types';

export const createHelpOffer = async (data: HelpOfferRequest): Promise<HelpOfferResponse> => {
  const response = await apiClient.post<HelpOfferResponse>('/help-offers', data);
  return response.data;
};

export const updateHelpOfferStatus = async (id: number, status: string): Promise<HelpOfferResponse> => {
  const response = await apiClient.patch<HelpOfferResponse>(`/help-offers/${id}/status`, null, {
    params: { status }
  });
  return response.data;
};