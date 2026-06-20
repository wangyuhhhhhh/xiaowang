<template>
  <div class="archive-page">
    <h2 class="page-title">分类归档</h2>
    <div class="cat-grid" v-loading="loading">
      <div v-for="cat in list" :key="cat.id" class="cat-card" @click="router.push(`/search?categoryId=${cat.id}`)">
        <h3>{{ cat.name }}</h3>
        <p v-if="cat.description">{{ cat.description }}</p>
        <span class="cat-count">{{ cat.count }} 篇文章</span>
      </div>
      <EmptyState v-if="!list.length && !loading" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getCategoryList } from '../../api/article'
import EmptyState from '../../components/EmptyState.vue'

const router = useRouter()
const list = ref([])
const loading = ref(false)

onMounted(async () => {
  loading.value = true
  try {
    const res = await getCategoryList()
    list.value = res.data
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.page-title {
  font-size: 22px;
  margin-bottom: 20px;
}
.cat-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  gap: 20px;
}
.cat-card {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: var(--card-padding);
  cursor: pointer;
  transition: box-shadow 0.2s;
}
.cat-card:hover {
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}
.cat-card h3 {
  font-size: 18px;
  margin-bottom: 8px;
}
.cat-card p {
  color: var(--text-secondary);
  font-size: 13px;
  margin-bottom: 12px;
}
.cat-count {
  color: var(--theme-color);
  font-size: 12px;
}
</style>
