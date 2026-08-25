export interface User {
  trackingId: string
  firstName: string
  lastName: string
  phone: string
  email: string
  password: string
  roles: string
  country: string
  actif: boolean
}

export interface RegisterRequest {
  firstName: string
  lastName: string
  phone: string
  email: string
  password: string
  role: string
  country: string
}

export interface LoginRequest {
  email: string
  password: string
}

export interface LoginResponse {
  token: string
  refreshToken: string
  type: string
  id: number
  firstName: string
  lastName: string
  phone: string
  email: string
  roles: string
  rolesList: string[]
  trackingId: string
  actif: boolean
  country: string
}

export interface UpdateUserProfileRequest {
  firstName?: string | null
  lastName?: string | null
  phone?: string | null
  country: string | null
}
