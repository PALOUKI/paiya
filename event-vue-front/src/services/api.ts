import axios from 'axios'
import { useAuthStore } from '@/stores/auth'
import router from '@/router'

const rawUrl = import.meta.env.VITE_API_BASE_URL || 'http://localhost:9082'

// If VITE_API_BASE_URL is already a full path like "/api", use it directly.
// Otherwise (e.g. "http://localhost:8082"), append "/api".
const baseUrl = rawUrl.endsWith('/api') ? rawUrl : `${rawUrl}/api`

// Public API client (no auth required) — for events, categories, ticket templates
export const publicApi = axios.create({
  baseURL: baseUrl,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Authenticated API client (with Bearer token interceptor)
export const apiClient = axios.create({
  baseURL: baseUrl,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Request interceptor: attach token
apiClient.interceptors.request.use(
  (config) => {
    const authStore = useAuthStore()
    if (authStore.token) {
      config.headers.Authorization = `Bearer ${authStore.token}`
    }
    return config
  },
  (error) => Promise.reject(error),
)

// Response interceptor: handle 401 — redirect to login
// Skip redirect for login/register endpoints to avoid race condition
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    const url = error.config?.url || ''
    const isAuthEndpoint = url.includes('/user/login') || url.includes('/user/register')
    if (error.response?.status === 401 && !isAuthEndpoint) {
      const authStore = useAuthStore()
      authStore.logout()
      router.push('/login')
    }
    return Promise.reject(error)
  },
)
