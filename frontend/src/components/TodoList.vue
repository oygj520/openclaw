<template>
  <div class="space-y-3">
    <!-- Loading State -->
    <div v-if="loading" class="text-center py-12">
      <div class="animate-spin w-8 h-8 border-2 border-primary-500 border-t-transparent rounded-full mx-auto"></div>
      <p class="text-slate-500 mt-3">加载中...</p>
    </div>

    <!-- Empty State -->
    <div v-else-if="todos.length === 0" class="text-center py-12 bg-white rounded-xl border border-slate-200">
      <svg class="w-16 h-16 text-slate-300 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2" />
      </svg>
      <p class="text-slate-500">暂无任务</p>
      <p class="text-slate-400 text-sm mt-1">点击上方按钮添加新任务</p>
    </div>

    <!-- Todo Items -->
    <div v-else>
      <TodoItem
        v-for="todo in todos"
        :key="todo.id"
        :todo="todo"
        class="animate-fadeIn"
        @edit="$emit('edit', todo)"
        @delete="$emit('delete', todo.id)"
        @status-change="$emit('status-change', $event)"
      />
    </div>
  </div>
</template>

<script setup>
import TodoItem from './TodoItem.vue'

defineProps({
  todos: Array,
  loading: Boolean
})

defineEmits(['edit', 'delete', 'status-change'])
</script>
