<template>
  <div class="search-page">
    <h2 class="page-title" v-if="keyword">搜索：{{ keyword }}</h2>
    <h2 class="page-title" v-else-if="categoryId">分类文章</h2>
    <h2 class="page-title" v-else-if="tagId">标签文章</h2>
    <div class="search-results">
      <ArticleCard v-for="item in list" :key="item.id" :article="item" />
      <Pagination :total="total" :page="page" :size="size" @change="loadData" />
      <EmptyState v-if="!list.length && !loading" text="没有找到相关文章" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import { getArticleList } from '../../api/article'
import ArticleCard from '../../components/ArticleCard.vue'
import Pagination from '../../components/Pagination.vue'
import EmptyState from '../../components/EmptyState.vue'

const route = useRoute()
const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const loading = ref(false)

const keyword = ref('')
const categoryId = ref(null)
const tagId = ref(null)

async function loadData(p) {
  if (p) page.value = p
  loading.value = true
  try {
    const params = { page: page.value, size: size.value }
    if (keyword.value) params.keyword = keyword.value
    if (categoryId.value) params.categoryId = categoryId.value
    if (tagId.value) params.tagId = tagId.value
    const res = await getArticleList(params)
    list.value = res.data.records || []
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

function parseQuery() {
  keyword.value = route.query.q || ''
  categoryId.value = route.query.categoryId || null
  tagId.value = route.query.tagId || null
  page.value = 1
  loadData()
}

onMounted(() => parseQuery())
watch(() => route.query, parseQuery)
</script>

<style scoped>
.page-title {
  font-size: 22px;
  margin-bottom: 20px;
}
.search-results {
  display: flex;
  flex-direction: column;
  gap: 20px;
}
</style>
