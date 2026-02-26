<template>
  <div class="min-h-screen bg-slate-50">
    <!-- Header -->
    <header class="bg-white border-b border-slate-200 sticky top-0 z-10">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between items-center h-16">
          <div class="flex items-center gap-3">
            <div class="w-8 h-8 bg-primary-500 rounded-lg flex items-center justify-center">
              <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-6 9l2 2 4-4" />
              </svg>
            </div>
            <h1 class="text-xl font-semibold text-slate-800">Todo List</h1>
          </div>
          
          <div class="flex items-center gap-4">
            <span class="text-sm text-slate-600">{{ authStore.username }}</span>
            <button
              @click="logout"
              class="text-sm text-slate-500 hover:text-slate-700 transition-colors"
            >
              退出登录
            </button>
          </div>
        </div>
      </div>
    </header>

    <!-- Main Content -->
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <!-- Stats -->
      <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-8">
        <div class="bg-white rounded-xl p-4 border border-slate-200 shadow-sm">
          <div class="flex items-center gap-3">
            <div class="w-10 h-10 bg-amber-100 rounded-lg flex items-center justify-center">
              <svg class="w-5 h-5 text-amber-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <div>
              <p class="text-sm text-slate-500">待办</p>
              <p class="text-2xl font-semibold text-slate-800">{{ todoStore.todoList.length }}</p>
            </div>
          </div>
        </div>
        
        <div class="bg-white rounded-xl p-4 border border-slate-200 shadow-sm">
          <div class="flex items-center gap-3">
            <div class="w-10 h-10 bg-blue-100 rounded-lg flex items-center justify-center">
              <svg class="w-5 h-5 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z" />
              </svg>
            </div>
            <div>
              <p class="text-sm text-slate-500">进行中</p>
              <p class="text-2xl font-semibold text-slate-800">{{ todoStore.inProgressList.length }}</p>
            </div>
          </div>
        </div>
        
        <div class="bg-white rounded-xl p-4 border border-slate-200 shadow-sm">
          <div class="flex items-center gap-3">
            <div class="w-10 h-10 bg-green-100 rounded-lg flex items-center justify-center">
              <svg class="w-5 h-5 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <div>
              <p class="text-sm text-slate-500">已完成</p>
              <p class="text-2xl font-semibold text-slate-800">{{ todoStore.completedList.length }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Add Todo Button -->
      <div class="mb-6">
        <button
          @click="showAddModal = true"
          class="inline-flex items-center gap-2 bg-primary-500 text-white px-4 py-2 rounded-lg hover:bg-primary-600 transition-colors shadow-sm"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4" />
          </svg>
          添加任务
        </button>
      </div>

      <!-- Todo List -->
      <TodoList
        :todos="todoStore.todos"
        :loading="todoStore.loading"
        @edit="editTodo"
        @delete="deleteTodo"
        @status-change="handleStatusChange"
      />

      <!-- Add/Edit Modal -->
      <TodoModal
        v-if="showAddModal || editingTodo"
        :todo="editingTodo"
        @close="closeModal"
        @save="handleSave"
      />
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useTodoStore, useAuthStore } from '../stores/todo'
import TodoList from '../components/TodoList.vue'
import TodoModal from '../components/TodoModal.vue'

const router = useRouter()
const todoStore = useTodoStore()
const authStore = useAuthStore()

const showAddModal = ref(false)
const editingTodo = ref(null)

onMounted(() => {
  todoStore.fetchTodos()
})

function logout() {
  authStore.logout()
  router.push('/login')
}

function editTodo(todo) {
  editingTodo.value = todo
}

async function deleteTodo(id) {
  if (confirm('确定要删除这个任务吗？')) {
    await todoStore.deleteTodo(id)
  }
}

async function handleStatusChange({ id, status }) {
  await todoStore.updateStatus(id, status)
}

function closeModal() {
  showAddModal.value = false
  editingTodo.value = null
}

async function handleSave(todoData) {
  try {
    if (editingTodo.value) {
      await todoStore.updateTodo(editingTodo.value.id, todoData)
    } else {
      await todoStore.createTodo(todoData)
    }
    closeModal()
  } catch (e) {
    console.error('Save failed:', e)
  }
}
</script>
