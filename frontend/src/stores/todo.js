import { defineStore } from 'pinia'
import { todoApi, authApi } from '../api/todo'
import { ref, computed } from 'vue'

export const useTodoStore = defineStore('todo', () => {
  const todos = ref([])
  const loading = ref(false)
  const error = ref(null)

  // Computed
  const todoList = computed(() => todos.value.filter(t => t.status === 'TODO'))
  const inProgressList = computed(() => todos.value.filter(t => t.status === 'IN_PROGRESS'))
  const completedList = computed(() => todos.value.filter(t => t.status === 'COMPLETED'))

  // Actions
  async function fetchTodos() {
    loading.value = true
    error.value = null
    try {
      const response = await todoApi.getAll()
      todos.value = response.data
    } catch (e) {
      error.value = e.response?.data?.message || 'Failed to fetch todos'
    } finally {
      loading.value = false
    }
  }

  async function createTodo(todoData) {
    loading.value = true
    error.value = null
    try {
      const response = await todoApi.create(todoData)
      todos.value.push(response.data)
      return response.data
    } catch (e) {
      error.value = e.response?.data?.message || 'Failed to create todo'
      throw e
    } finally {
      loading.value = false
    }
  }

  async function updateTodo(id, todoData) {
    loading.value = true
    error.value = null
    try {
      const response = await todoApi.update(id, todoData)
      const index = todos.value.findIndex(t => t.id === id)
      if (index !== -1) {
        todos.value[index] = response.data
      }
      return response.data
    } catch (e) {
      error.value = e.response?.data?.message || 'Failed to update todo'
      throw e
    } finally {
      loading.value = false
    }
  }

  async function updateStatus(id, status) {
    try {
      const response = await todoApi.updateStatus(id, status)
      const index = todos.value.findIndex(t => t.id === id)
      if (index !== -1) {
        todos.value[index] = response.data
      }
      return response.data
    } catch (e) {
      error.value = e.response?.data?.message || 'Failed to update status'
      throw e
    }
  }

  async function deleteTodo(id) {
    try {
      await todoApi.delete(id)
      todos.value = todos.value.filter(t => t.id !== id)
    } catch (e) {
      error.value = e.response?.data?.message || 'Failed to delete todo'
      throw e
    }
  }

  return {
    todos,
    loading,
    error,
    todoList,
    inProgressList,
    completedList,
    fetchTodos,
    createTodo,
    updateTodo,
    updateStatus,
    deleteTodo,
  }
})

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem('token') || null)
  const username = ref(localStorage.getItem('username') || null)
  const isAuthenticated = computed(() => !!token.value)

  async function login(usernameInput, password) {
    try {
      const response = await authApi.login(usernameInput, password)
      token.value = response.data.token
      username.value = response.data.username
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('username', response.data.username)
      return response.data
    } catch (e) {
      throw e
    }
  }

  async function register(usernameInput, password, email) {
    try {
      const response = await authApi.register(usernameInput, password, email)
      token.value = response.data.token
      username.value = response.data.username
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('username', response.data.username)
      return response.data
    } catch (e) {
      throw e
    }
  }

  function logout() {
    token.value = null
    username.value = null
    localStorage.removeItem('token')
    localStorage.removeItem('username')
  }

  return {
    token,
    username,
    isAuthenticated,
    login,
    register,
    logout,
  }
})
