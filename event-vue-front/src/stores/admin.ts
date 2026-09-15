import { defineStore } from 'pinia'
import type { AdminUser } from '@/interfaces/admin'
import { adminService } from '@/services/admin.service'

interface AdminState {
  users: AdminUser[]
  organizers: AdminUser[]
  pendingOrganizers: AdminUser[]
  events: any[]
  loading: boolean
  error: string | null
}

export const useAdminStore = defineStore('admin', {
  state: (): AdminState => ({
    users: [],
    organizers: [],
    pendingOrganizers: [],
    events: [],
    loading: false,
    error: null,
  }),
  getters: {
    totalUsers: (state) => state.users.length,
    totalOrganizers: (state) => state.organizers.length,
    pendingCount: (state) => state.pendingOrganizers.length,
    activeOrganizers: (state) => state.organizers.filter(o => o.actif).length,
    totalEvents: (state) => state.events.length,
    activeUsers: (state) => state.users.filter(u => u.actif).length,
  },
  actions: {
    async fetchAllUsers() {
      try {
        this.loading = true
        this.error = null
        this.users = await adminService.getAllUsers()
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur chargement utilisateurs'
      } finally {
        this.loading = false
      }
    },

    async fetchOrganizers() {
      try {
        this.loading = true
        this.error = null
        this.organizers = await adminService.getUsersByRole('ADMIN_EVENT')
        this.pendingOrganizers = this.organizers.filter(o => !o.actif)
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur chargement organisateurs'
      } finally {
        this.loading = false
      }
    },

    async fetchEvents() {
      try {
        this.loading = true
        this.error = null
        this.events = await adminService.getAllEvents()
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur chargement événements'
      } finally {
        this.loading = false
      }
    },

    async activateUser(trackingId: string) {
      try {
        await adminService.activateUser(trackingId)
        const user = this.users.find(u => u.trackingId === trackingId)
        if (user) user.actif = true
        const org = this.organizers.find(o => o.trackingId === trackingId)
        if (org) org.actif = true
        this.pendingOrganizers = this.organizers.filter(o => !o.actif)
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur activation'
        throw err
      }
    },

    async deactivateUser(trackingId: string) {
      try {
        await adminService.deactivateUser(trackingId)
        const user = this.users.find(u => u.trackingId === trackingId)
        if (user) user.actif = false
        const org = this.organizers.find(o => o.trackingId === trackingId)
        if (org) org.actif = false
        this.pendingOrganizers = this.organizers.filter(o => !o.actif)
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur désactivation'
        throw err
      }
    },

    async deleteEvent(trackingId: string) {
      try {
        await adminService.deleteEvent(trackingId)
        this.events = this.events.filter(e => e.uuid !== trackingId)
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur suppression événement'
        throw err
      }
    },

    async deleteUser(trackingId: string) {
      try {
        await adminService.deleteUser(trackingId)
        this.users = this.users.filter(u => u.trackingId !== trackingId)
        this.organizers = this.organizers.filter(o => o.trackingId !== trackingId)
        this.pendingOrganizers = this.organizers.filter(o => !o.actif)
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erreur suppression utilisateur'
        throw err
      }
    }
  }
})
