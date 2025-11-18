import api from './axiosConfig';
import { ValidationRequest, ValidationResponse } from '../types/api.types';

export const validationApi = {
  validate: async (data: ValidationRequest): Promise<ValidationResponse> => {
    const response = await api.post<ValidationResponse>('/validation/scan', data);
    return response.data;
  },
};

