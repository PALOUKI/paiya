<template>
  <!-- Logo + Nav (Sticky wrapper) -->
  <div
    :class="[
      'fixed top-0 left-0 w-full z-[100] transition-all duration-500 px-8 py-4',
      isScrolled || !isHome
        ? 'bg-white/90 backdrop-blur-xl py-3'
        : 'bg-transparent pt-10',
    ]"
  >
    <div class="max-w-[115rem] mx-auto flex items-center justify-between">
      <div class="flex items-center gap-2 pl-4 md:pl-8">
        <router-link to="/" class="flex items-center justify-center">
          <img
            src="@/assets/images/logo.svg"
            class="h-6 md:h-8 w-auto transition-transform duration-500"
            :class="{ 'scale-90': isScrolled || !isHome }"
            style="
              filter: invert(62%) sepia(83%) saturate(3025%) hue-rotate(10deg) brightness(103%)
                contrast(101%);
            "
            alt="Logo"
          />
        </router-link>
      </div>

      <!-- Desktop Navigation -->
      <div
        class="hidden md:flex items-center gap-1 flex-1 justify-center ml-auto mr-12"
      >
        <button
          v-for="item in navItems"
          :key="item.id"
          @click="goToSection(item.id)"
          class="relative px-4 py-2 text-[12px] font-bold tracking-wider transition-colors rounded-xl"
          :class="
            activeSection === item.id
              ? 'text-primary bg-primary/5'
              : 'text-on-primary/70 hover:text-primary hover:bg-gray-50'
          "
        >
          {{ item.label }}
        </button>

        <div class="w-px h-5 bg-gray-200 mx-2"></div>

        <router-link
          to="/events"
          class="relative px-4 py-2 text-[12px] font-bold tracking-wider transition-colors rounded-xl"
          :class="
            isEvents
              ? 'text-primary bg-primary/5'
              : 'text-on-primary/70 hover:text-primary hover:bg-gray-50'
          "
          >Évènements</router-link
        >

        <router-link
          v-if="authStore.isAuthenticated"
          to="/my-tickets"
          class="relative px-4 py-2 text-[12px] font-bold tracking-wider transition-colors rounded-xl"
          :class="
            route.path === '/my-tickets'
              ? 'text-primary bg-primary/5'
              : 'text-on-primary/70 hover:text-primary hover:bg-gray-50'
          "
          >Mes Tickets</router-link
        >
      </div>

      <!-- Auth section - Desktop -->
      <div class="hidden md:flex items-center gap-4 flex-shrink-0">
        <template v-if="authStore.isAuthenticated">
          <router-link
            to="/profile"
            class="text-xs font-bold text-on-primary/50 hover:text-primary uppercase tracking-widest transition-colors"
          >
            {{ authStore.user?.firstName }} {{ authStore.user?.lastName }}
          </router-link>
          <button
            @click="authStore.logout()"
            class="px-8 py-3 text-[11px] font-bold uppercase tracking-widest bg-red-500 text-white rounded-full hover:shadow-lg transition-all"
          >
            Déconnexion
          </button>
        </template>
        <template v-else>
          <router-link
            to="/login"
            class="group relative px-8 py-3 text-[11px] font-bold uppercase tracking-widest text-on-primary border-2 border-on-primary rounded-full overflow-hidden transition-all duration-300"
          >
            <span class="relative z-10 group-hover:text-white transition-colors duration-300"
              >Login</span
            >
            <div
              class="absolute inset-0 bg-on-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"
            ></div>
          </router-link>
          <router-link
            to="/register"
            class="px-8 py-3 text-[11px] font-bold uppercase tracking-widest bg-primary text-white rounded-full hover:shadow-lg transition-all"
          >
            Register
          </router-link>
        </template>
      </div>

      <!-- Mobile Hamburger -->
      <button
        @click="mobileMenuOpen = !mobileMenuOpen"
        class="md:hidden flex flex-col gap-1.5 p-2 z-[110]"
        aria-label="Menu"
      >
        <span
          class="block w-6 h-[2px] bg-on-primary transition-all duration-300"
          :class="{ 'rotate-45 translate-y-[3.5px]': mobileMenuOpen }"
        ></span>
        <span
          class="block w-6 h-[2px] bg-on-primary transition-all duration-300"
          :class="{ 'opacity-0': mobileMenuOpen }"
        ></span>
        <span
          class="block w-6 h-[2px] bg-on-primary transition-all duration-300"
          :class="{ '-rotate-45 -translate-y-[3.5px]': mobileMenuOpen }"
        ></span>
      </button>
    </div>

    <!-- Mobile Menu Dropdown -->
    <div
      class="md:hidden overflow-hidden transition-all duration-500"
      :class="mobileMenuOpen ? 'max-h-[32rem] opacity-100' : 'max-h-0 opacity-0'"
    >
      <div class="flex flex-col items-center gap-5 py-6 px-8 bg-white border-t border-gray-100 shadow-xl rounded-b-2xl">
        <button
          v-for="item in navItems"
          :key="item.id"
          @click="goToSection(item.id); mobileMenuOpen = false"
          class="text-base font-bold transition-colors"
          :class="
            activeSection === item.id
              ? 'text-primary'
              : 'text-on-primary hover:text-primary'
          "
        >
          {{ item.label }}
        </button>
        <div class="w-16 h-px bg-gray-100"></div>
        <router-link
          to="/events"
          class="text-base font-bold text-on-primary hover:text-primary transition-colors"
          @click="mobileMenuOpen = false"
          >Évènements</router-link
        >
        <router-link
          v-if="authStore.isAuthenticated"
          to="/my-tickets"
          class="text-base font-bold text-on-primary hover:text-primary transition-colors"
          @click="mobileMenuOpen = false"
          >Mes Tickets</router-link
        >
        <div class="w-16 h-px bg-gray-100"></div>
        <template v-if="authStore.isAuthenticated">
          <router-link
            to="/profile"
            class="text-sm font-bold text-on-primary/50 hover:text-primary uppercase tracking-widest transition-colors"
            @click="mobileMenuOpen = false"
          >
            {{ authStore.user?.firstName }} {{ authStore.user?.lastName }}
          </router-link>
          <button
            @click="authStore.logout(); mobileMenuOpen = false"
            class="px-8 py-3 text-xs font-bold uppercase tracking-widest bg-red-500 text-white rounded-full"
          >
            Déconnexion
          </button>
        </template>
        <template v-else>
          <div class="flex gap-3">
            <router-link
              to="/login"
              class="px-8 py-3 text-xs font-bold uppercase tracking-widest text-on-primary border-2 border-on-primary rounded-full"
              @click="mobileMenuOpen = false"
              >Login</router-link
            >
            <router-link
              to="/register"
              class="px-8 py-3 text-xs font-bold uppercase tracking-widest bg-primary text-white rounded-full"
              @click="mobileMenuOpen = false"
              >Register</router-link
            >
          </div>
        </template>
      </div>
    </div>

  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()
const route = useRoute()
const router = useRouter()
const mobileMenuOpen = ref(false)

const isHome = computed(() => route.path === '/')
const isEvents = computed(() => route.path === '/events')

const navItems = [
  { id: 'accueil', label: 'Accueil' },
  { id: 'services', label: 'Services' },
  { id: 'avantages', label: 'À Propos' },
  { id: 'faq', label: 'FAQ' },
  { id: 'temoignages', label: 'Témoignages' },
  { id: 'contact', label: 'Contact' },
]

const activeSection = ref('accueil')

function goToSection(id: string) {
  if (route.path !== '/') {
    router.push({ path: '/', hash: `#${id}` })
  } else {
    const el = document.getElementById(id)
    if (el) {
      el.scrollIntoView({ behavior: 'smooth' })
    }
  }
}

const isScrolled = ref(false)
let scrollTimer: ReturnType<typeof setTimeout> | null = null

function updateActiveSection() {
  if (route.path !== '/') {
    activeSection.value = ''
    return
  }
  const scrollY = window.scrollY
  const viewportH = window.innerHeight
  const docH = document.documentElement.scrollHeight
  const isBottom = scrollY + viewportH >= docH - 5
  let current = navItems[0].id

  for (let i = 0; i < navItems.length; i++) {
    const el = document.getElementById(navItems[i].id)
    if (!el) continue
    const offsetTop = el.offsetTop
    const offsetBottom = offsetTop + el.offsetHeight

    if (isBottom && i === navItems.length - 1) {
      current = navItems[i].id
      break
    }

    const threshold = i < navItems.length - 1
      ? (document.getElementById(navItems[i + 1].id)?.offsetTop ?? docH) - 1
      : docH + viewportH
    if (scrollY >= offsetTop - 120 && scrollY + 120 < threshold) {
      current = navItems[i].id
    }
  }

  activeSection.value = current
}

function handleScroll() {
  isScrolled.value = window.scrollY > 50
  if (mobileMenuOpen.value) mobileMenuOpen.value = false
  if (scrollTimer) clearTimeout(scrollTimer)
  scrollTimer = setTimeout(updateActiveSection, 50)
}

onMounted(() => {
  window.addEventListener('scroll', handleScroll, { passive: true })
  updateActiveSection()
  if (route.hash) {
    setTimeout(() => {
      const el = document.getElementById(route.hash.slice(1))
      if (el) el.scrollIntoView({ behavior: 'smooth' })
    }, 300)
  }
})

onUnmounted(() => {
  window.removeEventListener('scroll', handleScroll)
})
</script>
