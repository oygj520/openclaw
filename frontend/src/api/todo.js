import api from './index'

export const todoApi = {
  getAll: () => api.get('/todos'),
  
  getById: (id) => api.get(`/todos/${id}`),
  
  create: (data) => api.post('/todos', data),
  
  update: (id, data) => api.put(`/todos/${id}`, data),
  
  updateStatus: (id, status) => api.patch(`/todos/${id}/status?status=${status}`),
  
  delete: (id) => api.delete(`/todos/${id}`),
  
  getByStatus: (status) => api.get(`/todos/status/${status}`),
  
  getByCategory: (category) => api.get(`/todos/category/${category}`),
}

export const authApi = {
  login: (username, password) => api.post('/auth/login', { username, password }),
  
  register: (username, password, email) => api.post('/auth/register', { username, password, email }),
}
