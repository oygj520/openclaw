<template>
  <div class="bg-white rounded-xl border border-slate-200 p-4 hover:shadow-md transition-shadow">
    <div class="flex items-start gap-4">
      <!-- Status Checkbox -->
      <button
        @click="cycleStatus"
        class="mt-0.5 flex-shrink-0"
      >
        <div 
          :class="[
            'w-5 h-5 rounded-full border-2 flex items-center justify-center transition-colors',
            todo.status === 'COMPLETED' 
              ? 'bg-green-500 border-green-500' 
              : todo.status === 'IN_PROGRESS'
              ? 'bg-blue-500 border-blue-500'
              : 'border-slate-300 hover:border-primary-400'
          ]"
        >
          <svg v-if="todo.status === 'COMPLETED'" class="w-3 h-3 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7" />
          </svg>
          <div v-else-if="todo.status === 'IN_PROGRESS'" class="w-2 h-2 bg-white rounded-full"></div>
        </div>
      </button>

      <!-- Content -->
      <div class="flex-1 min-w-0">
        <div class="flex items-start justify-between gap-4">
          <div class="flex-1 min-w-0">
            <h3 
              :class="[
                'font-medium text-slate-800',
                todo.status === 'COMPLETED' && 'line-through text-slate-400'
              ]"
            >
              {{ todo.title }}
            </h3>
            <p v-if="todo.description" class="text-sm text-slate-500 mt-1 line-clamp-2">
              {{ todo.description }}
            </p>
            <div class="flex items-center gap-3 mt-2">
              <span 
                :class="[
                  'text-xs px-2 py-0.5 rounded-full font-medium',
                  priorityColors[todo.priority]
                ]"
              >
                {{ priorityLabels[todo.priority] }}
              </span>
              <span v-if="todo.category" class="text-xs text-slate-400">
                {{ todo.category }}
              </span>
            </div>
          </div>

          <!-- Actions -->
          <div class="flex items-center gap-1">
            <button
              @click="$emit('edit', todo)"
              class="p-1.5 text-slate-400 hover:text-primary-500 hover:bg-slate-100 rounded-lg transition-colors"
            >
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
              </svg>
            </button>
            <button
              @click="$emit('delete', todo.id)"
              class="p-1.5 text-slate-400 hover:text-red-500 hover:bg-slate-100 rounded-lg transition-colors"
            >
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
              </svg>
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  todo: Object
})

const emit = defineEmits(['edit', 'delete', 'status-change'])

const priorityColors = {
  HIGH: 'bg-red-100 text-red-700',
  MEDIUM: 'bg-amber-100 text-amber-700',
  LOW: 'bg-slate-100 text-slate-600'
}

const priorityLabels = {
  HIGH: '高优先级',
  MEDIUM: '中优先级',
  LOW: '低优先级'
}

function cycleStatus() {
  const statusOrder = ['TODO', 'IN_PROGRESS', 'COMPLETED']
  const currentIndex = statusOrder.indexOf(props.todo.status)
  const nextStatus = statusOrder[(currentIndex + 1) % statusOrder.length]
  emit('status-change', { id: props.todo.id, status: nextStatus })
}
</script>
