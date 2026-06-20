<template>
  <div class="article-list">
    <div class="toolbar">
      <el-button type="primary" @click="router.push('/admin/article/edit')">写文章</el-button>
      <div style="flex:1" />
      <el-input v-model="keyword" placeholder="搜索标题..." clearable style="width:200px" @keyup.enter="loadData" />
    </div>
    <el-table :data="list" v-loading="loading" stripe style="width:100%">
      <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
            {{ row.status === 1 ? '已发布' : '草稿' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="viewCount" label="阅读" width="70" />
      <el-table-column label="置顶" width="70">
        <template #default="{ row }">{{ row.isTop ? '是' : '否' }}</template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="170" />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="router.push(`/admin/article/edit/${row.id}`)">编辑</el-button>
          <el-button size="small" @click="toggleStatus(row)">{{ row.status === 1 ? '下架' : '发布' }}</el-button>
          <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)">
            <template #reference>
              <el-button size="small" type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
    <div style="display:flex;justify-content:center;margin-top:20px">
      <el-pagination background layout="prev,pager,next" :total="total" :page-size="size" :current-page="page" @current-change="loadData" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getAdminArticleList, deleteArticle, updateArticleStatus } from '../../api/article'
import { ElMessage } from 'element-plus'

const router = useRouter()
const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const loading = ref(false)
const keyword = ref('')

async function loadData(p) {
  if (p) page.value = p
  loading.value = true
  try {
    const res = await getAdminArticleList({ page: page.value, size: size.value, keyword: keyword.value })
    list.value = res.data.records || []
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

async function toggleStatus(row) {
  const newStatus = row.status === 1 ? 0 : 1
  await updateArticleStatus(row.id, newStatus)
  ElMessage.success(newStatus === 1 ? '已发布' : '已下架')
  await loadData()
}

async function handleDelete(id) {
  await deleteArticle(id)
  ElMessage.success('已删除')
  await loadData()
}

onMounted(() => loadData())
</script>

<style scoped>
.toolbar {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  gap: 12px;
}
</style>
