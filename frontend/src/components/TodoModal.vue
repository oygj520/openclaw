<template>
  <div class="fixed inset-0 bg-black/50 flex items-center justify-center z-50 p-4" @click.self="$emit('close')">
    <div class="bg-white rounded-2xl w-full max-w-md shadow-xl animate-fadeIn">
      <div class="p-6 border-b border-slate-200">
        <h2 class="text-xl font-semibold text-slate-800">
          {{ todo ? '编辑任务' : '添加任务' }}
        </h2>
      </div>

      <form @submit.prevent="handleSubmit" class="p-6 space-y-5">
        <div>
          <label class="block text-sm font-medium text-slate-700 mb-1">标题 *</label>
          <input
            v-model="form.title"
            type="text"
            required
            class="w-full px-4 py-2.5 border border-slate-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500 outline-none transition-all"
            placeholder="输入任务标题"
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-slate-700 mb-1">描述</label>
          <textarea
            v-model="form.description"
            rows="3"
            class="w-full px-4 py-2.5 border border-slate-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500 outline-none transition-all resize-none"
            placeholder="输入任务描述（可选）"
          ></textarea>
        </div>

        <div class="grid grid-cols-2 gap-4">
          <div>
            <label class="block text-sm font-medium text-slate-700 mb-1">优先级</label>
            <select
              v-model="form.priority"
              class="w-full px-4 py-2.5 border border-slate-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500 outline-none transition-all bg-white"
            >
              <option value="HIGH">高</option>
              <option value="MEDIUM">中</option>
              <option value="LOW">低</option>
            </select>
          </div>

          <div>
            <label class="block text-sm font-medium text-slate-700 mb-1">分类</label>
            <input
              v-model="form.category"
              type="text"
              class="w-full px-4 py-2.5 border border-slate-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500 outline-none transition-all"
              placeholder="如：工作、学习"
            />
          </div>
        </div>

        <div class="flex gap-3 pt-2">
          <button
            type="button"
            @click="$emit('close')"
            class="flex-1 px-4 py-2.5 border border-slate-300 text-slate-700 rounded-lg hover:bg-slate-50 transition-colors font-medium"
          >
            取消
          </button>
          <button
            type="submit"
            :disabled="loading"
            class="flex-1 px-4 py-2.5 bg-primary-500 text-white rounded-lg hover:bg-primary-600 transition-colors font-medium disabled:opacity-50"
          >
            {{ loading ? '保存中...' : '保存' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  todo: Object
})

const emit = defineEmits(['close', 'save'])

const form = ref({
  title: '',
  description: '',
  priority: 'MEDIUM',
  category: ''
})

const loading = ref(false)

watch(() => props.todo, (newTodo) => {
  if (newTodo) {
    form.value = {
      title: newTodo.title,
      description: newTodo.description || '',
      priority: newTodo.priority,
      category: newTodo.category || ''
    }
  }
}, { immediate: true })

function handleSubmit() {
  emit('save', form.value)
}
</script>
