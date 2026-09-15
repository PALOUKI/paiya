<template>
  <div>
    <!-- Global Navbar (Hidden on Auth pages for immersion) -->
    <TheNavbar v-if="showNavbar" />

    <router-view />

    <!-- Mobile Bottom Navigation (Authenticated only) -->
    <nav
      v-if="authStore.isAuthenticated && showMobileNav"
      class="fixed bottom-6 left-1/2 -translate-x-1/2 bg-on-primary text-white px-6 py-3 rounded-2xl lg:hidden z-[100] shadow-2xl flex items-center gap-8 border border-white/10"
    >
      <router-link
        to="/"
        class="flex flex-col items-center gap-1 transition-all duration-300"
        :class="$route.path === '/' ? 'text-primary' : 'text-white/40'"
      >
        <svg class="h-5 w-5" viewBox="0 0 24 24" fill="currentColor">
          <path d="M19 3H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-7 14l-5-5 1.4-1.4 3.6 3.6 7.6-7.6L21 9.2l-9 7.8z"/>
        </svg>
        <span class="text-[8px] font-black uppercase tracking-widest">Évènements</span>
      </router-link>
      <router-link
        to="/my-tickets"
        class="flex flex-col items-center gap-1 transition-all duration-300"
        :class="$route.path === '/my-tickets' ? 'text-primary' : 'text-white/40'"
      >
        <svg class="h-5 w-5" fill="none" stroke="currentColor" stroke-width="2.5" viewBox="0 0 24 24">
          <path d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"/>
        </svg>
        <span class="text-[8px] font-black uppercase tracking-widest">Tickets</span>
      </router-link>
      <router-link
        to="/profile"
        class="flex flex-col items-center gap-1 transition-all duration-300"
        :class="$route.path === '/profile' ? 'text-primary' : 'text-white/40'"
      >
        <svg class="h-5 w-5" fill="none" stroke="currentColor" stroke-width="2.5" viewBox="0 0 24 24">
          <path d="M5.1 20c.8-2.4 3-4 5.9-4s5.1 1.6 5.9 4M15 10a3 3 0 11-6 0 3 3 0 016 0z"/>
        </svg>
        <span class="text-[8px] font-black uppercase tracking-widest">Profil</span>
      </router-link>
    </nav>
  </div>
</template>

<script setup lang="ts">
import { onMounted, computed } from 'vue'
import { initFlowbite } from 'flowbite'
import { useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import TheNavbar from './components/landing/TheNavbar.vue'

const route = useRoute()
const authStore = useAuthStore()

const showNavbar = computed(() => {
  const noNavPaths = ['/login', '/register']
  const isDashRoute = route.path.startsWith('/admin') || route.path.startsWith('/dashboard')
  return !noNavPaths.includes(route.path) && !isDashRoute
})

const showMobileNav = computed(() => {
  const noNavPaths = ['/login', '/register']
  const isDashRoute = route.path.startsWith('/admin') || route.path.startsWith('/dashboard')
  return !noNavPaths.includes(route.path) && !isDashRoute
})

onMounted(async () => {
  initFlowbite()
  if (authStore.refreshToken && authStore.token) {
    try {
      await authStore.refreshSession()
    } catch {
      // refresh failed — user will be redirected on next protected route access
    }
  }
})
</script>
