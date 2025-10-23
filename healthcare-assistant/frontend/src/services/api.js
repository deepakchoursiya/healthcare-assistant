import axios from 'axios';

const API_BASE_URL = '/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const symptomService = {
  checkSymptoms: async (symptomData) => {
    const response = await api.post('/symptoms/check', symptomData);
    return response.data;
  },
};

export const appointmentService = {
  getAvailableSlots: async () => {
    const response = await api.get('/appointments/slots');
    return response.data;
  },
  
  bookAppointment: async (appointmentData) => {
    const response = await api.post('/appointments/book', appointmentData);
    return response.data;
  },
};

export default api;