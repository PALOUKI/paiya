import { defineStore } from 'pinia'
import type { Event } from '@/interfaces/event'
import { eventService } from '@/services/event.service'

interface EventState {
  events: Event[]
  currentEvent: Event | null
  loading: boolean
  error: string | null
  page: number
  totalPages: number
  totalElements: number
}

export const useEventStore = defineStore('events', {
  state: (): EventState => ({
    events: [],
    currentEvent: null,
    loading: false,
    error: null,
    page: 0,
    totalPages: 0,
    totalElements: 0,
  }),
  getters: {
    popularEvents: (state) => state.events.slice(0, 4),
    hasNextPage: (state) => state.page < state.totalPages - 1,
    hasPrevPage: (state) => state.page > 0,
  },
  actions: {
    async fetchEvents(page = 0, size = 12) {
      try {
        this.loading = true
        this.error = null
        const result = await eventService.getAllEvents(page, size)
        this.events = result.content
        this.page = result.pageNumber
        this.totalPages = result.totalPages
        this.totalElements = result.totalElements
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Impossible de charger les événements'
        console.error('Erreur chargement événements:', err)
      } finally {
        this.loading = false
      }
    },

    async nextPage() {
      if (this.hasNextPage) {
        await this.fetchEvents(this.page + 1)
      }
    },

    async prevPage() {
      if (this.hasPrevPage) {
        await this.fetchEvents(this.page - 1)
      }
    },

    async toggleFavorite(trackingId: string) {
      try {
        await eventService.toggleFavorite(trackingId)
        const event = this.events.find((e) => e.uuid === trackingId)
        if (event) {
          event.isFavorite = !event.isFavorite
        }
        if (this.currentEvent?.uuid === trackingId) {
          this.currentEvent.isFavorite = !this.currentEvent.isFavorite
        }
      } catch (err: any) {
        console.error('Erreur toggle favorite:', err)
      }
    },

    setCurrentEvent(event: Event | null) {
      this.currentEvent = event
    },
  },
})
