import { defineStore } from 'pinia'
import type { Category } from '@/interfaces/category'
import { categoryService } from '@/services/category.service'

interface CategoryState {
  categories: Category[] | null
  currentCategory: Category | null
  loading: boolean
  error: string | null
}

export const useCategoryStore = defineStore('categories', {
  state: (): CategoryState => ({
    categories: null,
    currentCategory: null,
    loading: false,
    error: null,
  }),
  actions: {
    async getCategories() {
      try {
        this.loading = true

        const data = await categoryService.getCategories()
        this.categories = data
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Impossible de charger les categories'
        console.error('Impossible de charger les categories:', err)
      } finally {
        this.loading = false
      }
    },
  },
})
