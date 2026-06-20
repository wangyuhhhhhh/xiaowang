<template>
  <div class="archive-page">
    <h2 class="page-title">标签</h2>
    <div class="tag-cloud-page" v-loading="loading">
      <router-link
        v-for="tag in list"
        :key="tag.id"
        :to="`/search?tagId=${tag.id}`"
        class="tag-item"
        :style="{ fontSize: `${14 + tag.weight * 3}px` }"
      >{{ tag.name }} ({{ tag.count }})</router-link>
      <EmptyState v-if="!list.length && !loading" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getTagCloud } from '../../api/article'
import EmptyState from '../../components/EmptyState.vue'

const list = ref([])
const loading = ref(false)

onMounted(async () => {
  loading.value = true
  try {
    const res = await getTagCloud()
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
.tag-cloud-page {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: var(--card-padding);
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  align-items: center;
}
.tag-item {
  display: inline-block;
  padding: 4px 14px;
  background: var(--tag-bg);
  color: var(--theme-color);
  border-radius: 4px;
  transition: transform 0.2s;
}
.tag-item:hover {
  transform: scale(1.05);
}
</style>
