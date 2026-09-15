import { apiClient } from './api'
import type { Event } from '@/interfaces/event'

export interface PaginatedEvents {
  content: Event[]
  totalPages: number
  totalElements: number
  pageNumber: number
  pageSize: number
}

export interface EventResponse {
  uuid: string
  name: string
  description: string
  capacity: number
  startDateTime: string
  endDateTime: string
  images: string[]
  organizerId: string
  organizerName: string
  organizerEmail: string
  categoryId: string | null
  categoryName: string | null
}

function mapResponseToEvent(res: any): Event {
  return {
    uuid: res.trackingId || res.uuid,
    name: res.name,
    description: res.description,
    capacity: res.capacity,
    startDateTime: res.startDateTime,
    endDateTime: res.endDateTime,
    images: res.images || [],
    city: res.city || null,
    latitude: res.latitude || null,
    longitude: res.longitude || null,
    category: res.categoryId ? { uuid: res.categoryId, name: res.categoryName || '' } : null,
    isFavorite: false,
    organizerId: res.organizerId,
    organizerName: res.organizerName,
    organizerEmail: res.organizerEmail,
  }
}

export const eventService = {
  async getAllEvents(page = 0, size = 12, sort = ''): Promise<PaginatedEvents> {
    const response = await apiClient.get<EventResponse[] | { content: Event[] }>('/events/all', {
      params: { page, size, sort },
    })
    const data = response.data

    if (Array.isArray(data)) {
      const events = data.map(mapResponseToEvent)
      return {
        content: events,
        totalPages: 1,
        totalElements: events.length,
        pageNumber: 0,
        pageSize: events.length,
      }
    }

    return {
      content: (data.content || []).map(mapResponseToEvent),
      totalPages: data.totalPages || 1,
      totalElements: data.totalElements || 0,
      pageNumber: 0,
      pageSize: 12,
    }
  },

  async getEventsByOrganizer(organizerTrackingId: string): Promise<EventResponse[]> {
    const response = await apiClient.get<EventResponse[]>(`/events/organizer/${organizerTrackingId}`)
    return response.data
  },

  async createEvent(formData: FormData): Promise<EventResponse> {
    const response = await apiClient.post<EventResponse>('/events/create', formData, {
      headers: { 'Content-Type': undefined },
    })
    return response.data
  },

  async deleteEvent(trackingId: string): Promise<void> {
    await apiClient.delete(`/events/delete/${trackingId}`)
  },

  async updateEvent(trackingId: string, formData: FormData): Promise<EventResponse> {
    const response = await apiClient.put<EventResponse>(`/events/update/${trackingId}`, formData, {
      headers: { 'Content-Type': undefined },
    })
    return response.data
  },

  async addImagesToEvent(trackingId: string, images: File[]): Promise<EventResponse> {
    const fd = new FormData()
    for (const file of images) {
      fd.append('images', file)
    }
    const response = await apiClient.post<EventResponse>(`/events/${trackingId}/images`, fd, {
      headers: { 'Content-Type': undefined },
    })
    return response.data
  },

  async removeImageFromEvent(trackingId: string, imageIds: number[]): Promise<EventResponse> {
    const response = await apiClient.delete<EventResponse>(`/events/${trackingId}/images`, {
      data: imageIds,
    })
    return response.data
  },

  async toggleFavorite(trackingId: string): Promise<void> {
    await apiClient.post(`/events/${trackingId}/favorite`)
  },
}
