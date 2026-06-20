<template>
  <div class="dashboard" v-loading="loading">
    <div class="stat-grid">
      <div class="stat-card">
        <div class="stat-value">{{ data.articleCount || 0 }}</div>
        <div class="stat-label">文章总数</div>
      </div>
      <div class="stat-card">
        <div class="stat-value">{{ data.categoryCount || 0 }}</div>
        <div class="stat-label">分类数</div>
      </div>
      <div class="stat-card">
        <div class="stat-value">{{ data.tagCount || 0 }}</div>
        <div class="stat-label">标签数</div>
      </div>
      <div class="stat-card">
        <div class="stat-value">{{ data.totalViews || 0 }}</div>
        <div class="stat-label">总阅读量</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getDashboard } from '../../api/article'

const loading = ref(false)
const data = ref({})

onMounted(async () => {
  loading.value = true
  try {
    const res = await getDashboard()
    data.value = res.data
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.stat-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}
.stat-card {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: 24px;
  text-align: center;
}
.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: var(--theme-color);
}
.stat-label {
  margin-top: 8px;
  color: var(--text-secondary);
  font-size: 14px;
}
</style>
