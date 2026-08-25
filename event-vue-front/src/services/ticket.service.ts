import { apiClient, publicApi } from './api'
import type { Ticket, PurchaseTicketRequest, PurchasedTicketResponse } from '@/interfaces/ticket'

interface PaginatedResponse<T> {
  content: T[]
  totalPages: number
  totalElements: number
}

export const ticketService = {
  async getTemplateForEvent(trackingIdEvent: string): Promise<Ticket[]> {
    const response = await publicApi.get<PaginatedResponse<Ticket>>(`/ticket_template/getAllForOne/${trackingIdEvent}`)
    return response.data.content
  },

  async purchaseTicket(request: PurchaseTicketRequest): Promise<PurchasedTicketResponse[]> {
    const response = await apiClient.post('/purchased_ticket/purchase', request)
    return response.data
  },

  async getMyPurchasedTickets(buyerId: string, page = 0, size = 12): Promise<{ content: PurchasedTicketResponse[]; totalPages: number; totalElements: number; pageNumber: number }> {
    const response = await apiClient.get<PaginatedResponse<PurchasedTicketResponse> & { pageable: { pageNumber: number } }>(`/purchased_ticket/buyer/${buyerId}`, { params: { page, size } })
    return {
      content: response.data.content,
      totalPages: response.data.totalPages,
      totalElements: response.data.totalElements,
      pageNumber: (response.data as any).pageable?.pageNumber ?? page,
    }
  },

  async getMyPurchasedTicketForOneEvent(eventTrackingId: string, buyerTrackingId: string): Promise<PurchasedTicketResponse[]> {
    const response = await apiClient.get<PaginatedResponse<PurchasedTicketResponse>>(`/purchased_ticket/event/${eventTrackingId}/buyer/${buyerTrackingId}`)
    return response.data.content
  },

  async getPurchasedTicketBytrackingId(ticketTrackingId: string): Promise<PurchasedTicketResponse> {
    const response = await apiClient.get(`/purchased_ticket/${ticketTrackingId}`)
    return response.data
  },
}
