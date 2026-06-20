<template>
  <div class="home">
    <template v-if="loading">
      <el-skeleton :count="3" style="padding: 24px;" />
    </template>
    <template v-else>
      <ArticleCard v-for="item in list" :key="item.id" :article="item" />
      <Pagination :total="total" :page="page" :size="size" @change="loadData" />
      <EmptyState v-if="!list.length && !loading" />
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getArticleList } from '../../api/article'
import ArticleCard from '../../components/ArticleCard.vue'
import Pagination from '../../components/Pagination.vue'
import EmptyState from '../../components/EmptyState.vue'

const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const loading = ref(false)

async function loadData(p) {
  if (p) page.value = p
  loading.value = true
  try {
    const res = await getArticleList({ page: page.value, size: size.value })
    list.value = res.data.records || []
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

onMounted(() => loadData())
</script>

<style scoped>
.home {
  display: flex;
  flex-direction: column;
  gap: 20px;
}
</style>
