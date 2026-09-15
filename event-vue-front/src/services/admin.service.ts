import { apiClient } from './api'
import type { AdminUser } from '@/interfaces/admin'

export const adminService = {
  async getAllUsers(): Promise<AdminUser[]> {
    const response = await apiClient.get<AdminUser[]>('/user/all')
    return response.data
  },

  async getUsersByRole(role: string): Promise<AdminUser[]> {
    const response = await apiClient.get<AdminUser[]>(`/user/role/${role}`)
    return response.data
  },

  async activateUser(trackingId: string): Promise<AdminUser> {
    const response = await apiClient.patch<AdminUser>(`/user/etat/${trackingId}`, null, {
      params: { etat: true }
    })
    return response.data
  },

  async deactivateUser(trackingId: string): Promise<AdminUser> {
    const response = await apiClient.patch<AdminUser>(`/user/etat/${trackingId}`, null, {
      params: { etat: false }
    })
    return response.data
  },

  async deleteEvent(trackingId: string): Promise<void> {
    await apiClient.delete(`/events/delete/${trackingId}`)
  },

  async getAllEvents(): Promise<any[]> {
    const response = await apiClient.get('/events/all')
    return response.data
  },

  async deleteUser(trackingId: string): Promise<void> {
    await apiClient.delete(`/user/${trackingId}`)
  }
}
