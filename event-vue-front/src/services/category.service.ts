import { publicApi, apiClient } from './api'
import type { Category } from '@/interfaces/category'

interface PaginatedResponse<T> {
  content: T[]
  totalPages: number
  totalElements: number
}

export const categoryService = {
  async getCategories(): Promise<Category[]> {
    const response = await publicApi.get<PaginatedResponse<Category>>('/event-categories')
    return response.data.content
  },

  async createCategory(name: string): Promise<Category> {
    const response = await apiClient.post<Category>('/event-categories', { name })
    return response.data
  },

  async updateCategory(trackingId: string, name: string): Promise<Category> {
    const response = await apiClient.put<Category>(`/event-categories/${trackingId}`, { name })
    return response.data
  },

  async deleteCategory(trackingId: string): Promise<void> {
    await apiClient.delete(`/event-categories/${trackingId}`)
  },
}
