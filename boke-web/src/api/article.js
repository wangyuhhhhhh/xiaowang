import request from './request'

export const getArticleList = (params) => request.get('/front/article/list', { params })
export const getArticleDetail = (id) => request.get(`/front/article/${id}`)
export const getHotArticles = () => request.get('/front/article/hot')
export const getCategoryList = () => request.get('/front/category/list')
export const getTagList = () => request.get('/front/tag/list')
export const getTagCloud = () => request.get('/front/tag/cloud')
export const getSiteInfo = () => request.get('/front/site/info')

// Admin
export const loginApi = (data) => request.post('/admin/login', data)
export const logoutApi = () => request.post('/admin/logout')
export const getUserInfo = () => request.get('/admin/user/info')
export const updateUserInfo = (data) => request.put('/admin/user/info', data)
export const updatePassword = (data) => request.put('/admin/user/password', data)

export const getAdminArticleList = (params) => request.get('/admin/article/list', { params })
export const getAdminArticleDetail = (id) => request.get(`/admin/article/${id}`)
export const createArticle = (data) => request.post('/admin/article', data)
export const updateArticle = (id, data) => request.put(`/admin/article/${id}`, data)
export const deleteArticle = (id) => request.delete(`/admin/article/${id}`)
export const updateArticleStatus = (id, status) => request.put(`/admin/article/${id}/status`, { status })

export const getAdminCategoryList = () => request.get('/admin/category/list')
export const createCategory = (data) => request.post('/admin/category', data)
export const updateCategory = (id, data) => request.put(`/admin/category/${id}`, data)
export const deleteCategory = (id) => request.delete(`/admin/category/${id}`)

export const getAdminTagList = () => request.get('/admin/tag/list')
export const createTag = (data) => request.post('/admin/tag', data)
export const deleteTag = (id) => request.delete(`/admin/tag/${id}`)

export const getDashboard = () => request.get('/admin/dashboard')

export const uploadImage = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/admin/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}
