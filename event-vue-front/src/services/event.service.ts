import { apiClient } from './api'
import type { Event } from '@/interfaces/event'

export interface PaginatedEvents {
  content: Event[]
  totalPages: number
  totalElements: number
  pageNumber: number
  pageSize: number
}

export const eventService = {
  async getAllEvents(page = 0, size = 12, sort = ''): Promise<PaginatedEvents> {
    const response = await apiClient.get<{
      content: Event[]
      totalPages: number
      totalElements: number
      pageable: { pageNumber: number; pageSize: number }
    }>('/events/all', { params: { page, size, sort } })
    return {
      content: response.data.content,
      totalPages: response.data.totalPages,
      totalElements: response.data.totalElements,
      pageNumber: response.data.pageable.pageNumber,
      pageSize: response.data.pageable.pageSize,
    }
  },

  async toggleFavorite(trackingId: string): Promise<void> {
    const response = await apiClient.post(`/events/${trackingId}/favorite`)
  },
}
