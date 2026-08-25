export interface AdminUser {
  trackingId: string
  firstName: string
  lastName: string
  phone: string
  email: string
  actif: boolean
  role: string
  country: string
}

export interface AdminStats {
  totalUsers: number
  totalOrganizers: number
  pendingOrganizers: number
  activeOrganizers: number
  totalEvents: number
}
