<template>
  <div class="tag-list">
    <div class="toolbar">
      <el-button type="primary" @click="dialogVisible = true">新增标签</el-button>
    </div>
    <el-table :data="list" v-loading="loading" stripe>
      <el-table-column prop="name" label="名称" />
      <el-table-column label="操作" width="150">
        <template #default="{ row }">
          <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)">
            <template #reference>
              <el-button size="small" type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="新增标签" width="400px">
      <el-form label-width="80px">
        <el-form-item label="名称">
          <el-input v-model="name" @keyup.enter="handleSave" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAdminTagList, createTag, deleteTag } from '../../api/article'
import { ElMessage } from 'element-plus'

const list = ref([])
const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const name = ref('')

async function loadData() {
  loading.value = true
  try {
    const res = await getAdminTagList()
    list.value = res.data || []
  } finally {
    loading.value = false
  }
}

async function handleSave() {
  if (!name.value.trim()) return
  saving.value = true
  try {
    await createTag({ name: name.value })
    ElMessage.success('已创建')
    dialogVisible.value = false
    name.value = ''
    await loadData()
  } finally {
    saving.value = false
  }
}

async function handleDelete(id) {
  await deleteTag(id)
  ElMessage.success('已删除')
  await loadData()
}

onMounted(() => loadData())
</script>

<style scoped>
.toolbar {
  margin-bottom: 16px;
}
</style>
