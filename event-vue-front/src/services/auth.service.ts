import { apiClient } from './api'
import type {
  User,
  RegisterRequest,
  LoginRequest,
  LoginResponse,
  UpdateUserProfileRequest,
} from '@/interfaces/auth'

export const authService = {
  async registerUser(request: RegisterRequest): Promise<User> {
    const response = await apiClient.post('/user/register', request)
    return response.data
  },

  async loginUser(request: LoginRequest): Promise<LoginResponse> {
    const response = await apiClient.post('/user/login', request)
    return response.data
  },

  async refreshToken(refreshToken: string): Promise<LoginResponse> {
    const response = await apiClient.post('/user/refresh', { refreshToken })
    return response.data
  },

  async updateUserProfile(request: UpdateUserProfileRequest, trackingId: string): Promise<void> {
    const response = await apiClient.patch(`/user/profile/${trackingId}`, request)
    return response.data
  },

  async updateUserPassword(
    { oldPassword, newPassword }: { oldPassword: string; newPassword: string },
    trackingId: string,
  ): Promise<void> {
    const response = await apiClient.patch(`/user/password/${trackingId}`, {
      oldPassword,
      newPassword,
    })
    return response.data
  },
}
