import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const applianceApi = {
  getAll: (category) => api.get('/appliances', { params: { category } }),
  get247: () => api.get('/appliances/247'),
  getById: (id) => api.get(`/appliances/${id}`),
  create: (data) => api.post('/appliances', data),
  update: (id, data) => api.put(`/appliances/${id}`, data),
  delete: (id) => api.delete(`/appliances/${id}`),
};

export const dashboardApi = {
  getSummary: () => api.get('/dashboard/summary'),
};

export const costAnalysisApi = {
  estimate: (powerWatts, hoursPerDay) => 
    api.get('/cost-analysis', { params: { powerWatts, hoursPerDay } }),
};

export const settingsApi = {
  get: () => api.get('/settings'),
  update: (data) => api.put('/settings', data),
};

export default api;
