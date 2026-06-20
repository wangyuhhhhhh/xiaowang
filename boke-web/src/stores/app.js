import { defineStore } from 'pinia'
import { getSiteInfo, getHotArticles, getCategoryList, getTagCloud } from '../api/article'

export const useAppStore = defineStore('app', {
  state: () => ({
    siteInfo: null,
    hotArticles: [],
    categoryStats: [],
    tags: []
  }),
  actions: {
    async fetchSiteInfo() {
      const res = await getSiteInfo()
      this.siteInfo = res.data
    },
    async fetchSidebarData() {
      const [hotRes, catRes, tagRes] = await Promise.all([
        getHotArticles(),
        getCategoryList(),
        getTagCloud()
      ])
      this.hotArticles = hotRes.data
      this.categoryStats = catRes.data
      this.tags = tagRes.data
    }
  }
})
