import { createRouter, createWebHistory } from 'vue-router'
import FrontLayout from '../views/FrontLayout.vue'
import AdminLayout from '../views/admin/AdminLayout.vue'

const routes = [
  {
    path: '/',
    component: FrontLayout,
    children: [
      { path: '', name: 'Home', component: () => import('../views/front/HomeContent.vue') },
      { path: 'article/:id', name: 'ArticleDetail', component: () => import('../views/front/ArticleDetail.vue') },
      { path: 'category', name: 'CategoryArchive', component: () => import('../views/front/CategoryArchive.vue') },
      { path: 'tag', name: 'TagArchive', component: () => import('../views/front/TagArchive.vue') },
      { path: 'search', name: 'SearchResult', component: () => import('../views/front/SearchResult.vue') },
      { path: 'about', name: 'About', component: () => import('../views/front/About.vue') }
    ]
  },
  // 后台登录（独立布局）
  { path: '/admin/login', name: 'Login', component: () => import('../views/admin/Login.vue') },
  // 后台管理（AdminLayout 包裹）
  {
    path: '/admin',
    component: AdminLayout,
    redirect: '/admin/dashboard',
    children: [
      { path: 'dashboard', name: 'Dashboard', component: () => import('../views/admin/Dashboard.vue'), meta: { requiresAuth: true, title: '数据看板' } },
      { path: 'articles', name: 'ArticleList', component: () => import('../views/admin/ArticleList.vue'), meta: { requiresAuth: true, title: '文章管理' } },
      { path: 'article/edit/:id?', name: 'ArticleEdit', component: () => import('../views/admin/ArticleEdit.vue'), meta: { requiresAuth: true, title: '编辑文章' } },
      { path: 'categories', name: 'CategoryList', component: () => import('../views/admin/CategoryList.vue'), meta: { requiresAuth: true, title: '分类管理' } },
      { path: 'tags', name: 'TagList', component: () => import('../views/admin/TagList.vue'), meta: { requiresAuth: true, title: '标签管理' } },
      { path: 'profile', name: 'Profile', component: () => import('../views/admin/Profile.vue'), meta: { requiresAuth: true, title: '个人信息' } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    if (!token) {
      next('/admin/login')
      return
    }
  }
  next()
})

export default router
