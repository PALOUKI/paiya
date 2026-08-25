import { publicApi } from './api'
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
}
