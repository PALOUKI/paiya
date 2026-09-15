import { defineStore } from 'pinia'
import type { User, LoginRequest, RegisterRequest } from '@/interfaces/auth'
import { authService } from '@/services/auth.service'
import router from '@/router'

interface AuthState {
  user: User | null
  token: string | null
  refreshToken: string | null
  loading: boolean
  error: string | null
}

export const useAuthStore = defineStore('users', {
  state: (): AuthState => ({
    user: (() => {
      try {
        const saved = localStorage.getItem('user')
        return saved ? JSON.parse(saved) : null
      } catch {
        return null
      }
    })(),
    token: localStorage.getItem('token'),
    refreshToken: localStorage.getItem('refreshToken'),
    loading: false,
    error: null,
  }),
  getters: {
    isAuthenticated: (state) => !!state.token,
    isOrganizer: (state) => state.user?.roles?.includes('ADMIN_EVENT') ?? false,
    isTitanAdmin: (state) => {
      const roles = state.user?.roles || ''
      return roles.includes('TITAN_ADMIN')
    },
  },
  actions: {
    async login(request: LoginRequest) {
      try {
        this.loading = true
        this.error = null
        const response = await authService.loginUser(request)

        if (!response.actif) {
          this.error = 'Votre compte est en attente de validation par l\'administrateur.'
          return
        }

        this.token = response.token
        this.refreshToken = response.refreshToken
        this.user = {
          trackingId: response.trackingId,
          firstName: response.firstName,
          lastName: response.lastName,
          phone: response.phone,
          email: response.email,
          password: '',
          roles: response.roles,
          country: response.country,
          actif: response.actif,
        }
        localStorage.setItem('token', response.token)
        localStorage.setItem('refreshToken', response.refreshToken)
        localStorage.setItem('user', JSON.stringify(this.user))
        const roles = response.roles || ''
        if (roles.includes('TITAN_ADMIN')) {
          await router.push('/admin')
        } else if (roles.includes('ADMIN_EVENT')) {
          await router.push('/dashboard')
        } else {
          await router.push('/events')
        }
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Email ou mot de passe incorrect'
        console.error('Erreur connexion:', err)
      } finally {
        this.loading = false
      }
    },

    async register(request: RegisterRequest) {
      try {
        this.loading = true
        this.error = null
        await authService.registerUser(request)
        await router.push('/login')
      } catch (err: any) {
        this.error = err.response?.data?.message || "Erreur lors de l'inscription"
        console.error("Erreur inscription:", err)
      } finally {
        this.loading = false
      }
    },

    async refreshSession() {
      try {
        if (!this.refreshToken) throw new Error('No refresh token')
        const response = await authService.refreshToken(this.refreshToken)
        this.token = response.token
        this.refreshToken = response.refreshToken
        localStorage.setItem('token', response.token)
        localStorage.setItem('refreshToken', response.refreshToken)
      } catch {
        this.logout()
      }
    },

    logout() {
      this.user = null
      this.token = null
      this.refreshToken = null
      this.error = null
      localStorage.removeItem('user')
      localStorage.removeItem('token')
      localStorage.removeItem('refreshToken')
      router.push('/login')
    },

    clearError() {
      this.error = null
    },
  },
})
