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

    async createCategory(name: string) {
      try {
        this.loading = true
        await categoryService.createCategory(name)
        await this.getCategories()
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur lors de la creation'
        throw err
      } finally {
        this.loading = false
      }
    },

    async updateCategory(trackingId: string, name: string) {
      try {
        this.loading = true
        await categoryService.updateCategory(trackingId, name)
        await this.getCategories()
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur lors de la modification'
        throw err
      } finally {
        this.loading = false
      }
    },

    async deleteCategory(trackingId: string) {
      try {
        this.loading = true
        await categoryService.deleteCategory(trackingId)
        await this.getCategories()
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur lors de la suppression'
        throw err
      } finally {
        this.loading = false
      }
    },
  },
})
