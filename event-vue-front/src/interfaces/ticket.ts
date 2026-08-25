export interface Ticket {
  trackingId: string
  type: TicketType
  price: number
  nombreTicketDisponible: number
  nombreTicketVendu: number
  nombreTicketRestant: number
  isAvailable: boolean
  eventTrackingId: string
  creatorId: string
}

export interface PurchaseTicketRequest {
  buyerId: string
  templateTrackingId: string
  nombreTicketAchete: number
}

export interface PurchasedTicketResponse {
  ticketTrackingId: string
  buyerName: string
  nombreTicketAchete: number
  qrCodeUrl: string
  voucherCode: string
  status: TicketStatus
  type: TicketType
  prixUnitaire: number
  prixTotal: number
  eventTrackingId: string
}

enum TicketStatus {
  ACTIVE,
  INACTIVE,
}

enum TicketType {
  VIP,
  VVIP,
  STANDARD,
}
