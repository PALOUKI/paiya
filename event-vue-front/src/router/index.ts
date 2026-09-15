import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import HomeView from '../views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView,
    },
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/LoginView.vue'),
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/RegisterView.vue'),
    },
    {
      path: '/events',
      name: 'events',
      component: () => import('../views/EventView.vue'),
    },
    {
      path: '/profile',
      name: 'profile',
      component: () => import('../views/ProfileView.vue'),
    },
    {
      path: '/my-tickets',
      name: 'my-tickets',
      component: () => import('../views/MyTicketsView.vue'),
    },
    {
      path: '/terms',
      name: 'terms',
      component: () => import('../views/TermsOfService.vue'),
    },
    {
      path: '/confirmation/:trackingId',
      name: 'confirmation',
      component: () => import('../views/ConfirmationView.vue'),
    },
    {
      path: '/dashboard',
      name: 'organizer-dashboard',
      component: () => import('../views/OrganizerDashboard.vue'),
      meta: { requiresAuth: true },
    },
    {
      path: '/dashboard/events',
      name: 'organizer-events',
      component: () => import('../views/organizer/OrganizerEvents.vue'),
      meta: { requiresAuth: true },
    },
    // Admin routes
    {
      path: '/admin',
      name: 'admin-dashboard',
      component: () => import('../views/admin/AdminDashboard.vue'),
      meta: { requiresAuth: true, requiresAdmin: true },
    },
    {
      path: '/admin/organizers',
      name: 'admin-organizers',
      component: () => import('../views/admin/AdminOrganizers.vue'),
      meta: { requiresAuth: true, requiresAdmin: true },
    },
    {
      path: '/admin/events',
      name: 'admin-events',
      component: () => import('../views/admin/AdminEvents.vue'),
      meta: { requiresAuth: true, requiresAdmin: true },
    },
    {
      path: '/admin/users',
      name: 'admin-users',
      component: () => import('../views/admin/AdminUsers.vue'),
      meta: { requiresAuth: true, requiresAdmin: true },
    },
    {
      path: '/admin/categories',
      name: 'admin-categories',
      component: () => import('../views/admin/AdminCategories.vue'),
      meta: { requiresAuth: true, requiresAdmin: true },
    },
  ],
})

// Routes that don't require authentication
const publicRoutes = ['home', 'login', 'register', 'events', 'terms', 'confirmation']

router.beforeEach((to, _from) => {
  const authStore = useAuthStore()

  // Not authenticated -> redirect to login
  if (!authStore.isAuthenticated && !publicRoutes.includes(to.name as string) && !to.meta.requiresAuth) {
    return { name: 'login' }
  }

  // Authenticated but trying to access login/register
  if (authStore.isAuthenticated && ['login', 'register'].includes(to.name as string)) {
    if (authStore.isTitanAdmin) return { name: 'admin-dashboard' }
    if (authStore.isOrganizer) return { name: 'organizer-dashboard' }
    return { name: 'events' }
  }

  // Admin route but user is not TITAN_ADMIN
  if (to.meta.requiresAdmin && !authStore.isTitanAdmin) {
    return { name: 'events' }
  }
})

export default router
