<template>
  <div
    class="bg-bg min-h-screen font-sans antialiased text-on-primary selection:bg-primary selection:text-white pt-20 lg:pt-24"
  >
    <main v-if="activePage === 'home-page'" class="pb-16">
      <header class="px-6 pt-6 pb-4 lg:px-10 lg:pt-8">
        <div class="max-w-[105rem] mx-auto px-4 lg:px-8">
          <div class="flex items-center justify-between mb-6">
            <div v-reveal="{ delay: 100 }">
              <p class="text-[10px] font-bold uppercase tracking-[0.32em] text-on-primary/30">
                Explorez le Rythme
              </p>
              <h1
                class="text-2xl md:text-3xl lg:text-4xl font-extrabold text-on-primary mt-1 italic"
              >
                Découvrez Des
                <span class="text-primary underline decoration-primary/20 underline-offset-8"
                  >Événements</span
                >
                <br />
                D'Exception.
              </h1>
            </div>


          </div>

          <!-- Search Bar Pro -->
          <div class="relative max-w-xl" v-reveal="{ delay: 200 }">
            <div class="absolute left-4 top-1/2 h-4 w-4 -translate-y-1/2 text-primary/40">
              <svg fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
                <circle cx="11" cy="11" r="8" />
                <path d="m21 21-4.3-4.3" />
              </svg>
            </div>
            <input
              v-model="searchQuery"
              type="text"
              placeholder="Rechercher une émotion, un lieu, un artiste..."
              class="w-full rounded-full border border-gray-200 px-12 py-2.5 text-on-primary placeholder-on-primary/20 outline-none focus:border-primary transition-colors text-sm font-medium bg-transparent"
            />
          </div>
        </div>
      </header>

      <!-- Popular Events (4 latest) -->
      <section class="px-6 pb-6 lg:px-10">
        <div class="max-w-[105rem] mx-auto px-4 lg:px-8">
          <div class="flex items-center justify-between mb-4" v-reveal>
            <h2 class="text-lg lg:text-xl font-extrabold text-on-primary italic tracking-tight">
              Derniers <span class="text-primary italic">Événements</span>
            </h2>
          </div>

          <div
            v-if="eventStore.loading && eventStore.events.length === 0"
            class="flex justify-center py-12"
          >
            <LoadingWave />
          </div>

          <div
            v-else
            class="grid gap-4 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4"
          >
            <EventCard
              v-for="(event, index) in eventStore.popularEvents"
              :key="event.uuid"
              :event="toCardEvent(event)"
              v-reveal="{ delay: 300 + index * 100 }"
              @click="selectEvent(event)"
            />
          </div>
        </div>
      </section>

      <!-- Categories Section -->
      <section class="px-6 pb-6 lg:px-10">
        <div class="max-w-[105rem] mx-auto px-4 lg:px-8">
          <div class="flex items-center justify-between mb-4">
            <h2 class="text-lg font-extrabold text-on-primary italic tracking-tight">
              Catégories
            </h2>
            <button
              @click="toggleFavoritesFilter"
              :class="
                showFavorites
                  ? 'bg-red-500 text-white scale-105'
                  : 'bg-white text-on-primary border border-gray-100 hover:border-red-300'
              "
              class="flex-shrink-0 rounded-xl px-3.5 py-2 text-[9px] font-black transition-all duration-300 uppercase tracking-widest flex items-center gap-1.5"
            >
              <svg class="w-3.5 h-3.5" :class="showFavorites ? 'fill-current' : ''" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5">
                <path d="M20.8 4.6a5.4 5.4 0 0 0-7.6 0L12 5.8l-1.2-1.2a5.4 5.4 0 0 0-7.6 7.6L12 21l8.8-8.8a5.4 5.4 0 0 0 0-7.6Z" />
              </svg>
              Favoris
            </button>
          </div>
          <div class="flex gap-2 overflow-x-auto pb-3 scrollbar-hide">
            <button
              @click="selectCategory(null)"
              :class="
                selectedCategory === null
                  ? 'bg-on-primary text-white scale-105'
                  : 'bg-white text-on-primary border border-gray-100 hover:border-primary/30'
              "
              class="flex-shrink-0 rounded-xl px-3.5 py-2 text-[9px] font-black transition-all duration-300 uppercase tracking-widest"
            >
              Tout
            </button>
            <button
              v-for="cat in categories"
              :key="cat.name"
              @click="selectCategory(cat.name)"
              :class="
                cat.active
                  ? 'bg-on-primary text-white scale-105'
                  : 'bg-white text-on-primary border border-gray-100 hover:border-primary/30'
              "
              class="flex-shrink-0 rounded-xl px-3.5 py-2 text-[9px] font-black transition-all duration-300 uppercase tracking-widest"
            >
              {{ cat.name }}
            </button>
          </div>
        </div>
      </section>

      <!-- All Events (paginated + filtered by category) -->
      <section class="px-6 pb-12 lg:px-10">
        <div class="max-w-[105rem] mx-auto px-4 lg:px-8">
          <div class="flex items-center justify-between mb-4">
            <h2 class="text-lg lg:text-xl font-extrabold text-on-primary italic tracking-tight">
              Tous les <span class="text-primary italic">Événements</span>
            </h2>
            <span class="text-[9px] font-black uppercase tracking-widest text-on-primary/30">
              {{ eventStore.totalElements }} résultat(s)
            </span>
          </div>

          <div
            v-if="eventStore.loading"
            class="flex justify-center py-12"
          >
            <LoadingWave />
          </div>

          <div
            v-else-if="filteredEvents.length === 0"
            class="text-center py-12 bg-white rounded-2xl border border-dashed border-gray-200"
          >
            <div class="mb-3">
              <svg v-if="showFavorites" class="w-10 h-10 mx-auto text-red-300" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M20.8 4.6a5.4 5.4 0 0 0-7.6 0L12 5.8l-1.2-1.2a5.4 5.4 0 0 0-7.6 7.6L12 21l8.8-8.8a5.4 5.4 0 0 0 0-7.6Z" />
              </svg>
              <svg v-else class="w-10 h-10 mx-auto text-on-primary/20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
                <circle cx="11" cy="11" r="8"/>
                <path d="m21 21-4.3-4.3"/>
              </svg>
            </div>
            <p class="text-on-primary/40 font-bold uppercase tracking-widest text-[10px]">
              {{ showFavorites ? 'Aucun favori pour le moment' : 'Aucun événement trouvé pour cette catégorie' }}
            </p>
          </div>

          <div
            v-else
            class="grid gap-4 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 mb-6"
          >
            <EventCard
              v-for="(event, index) in filteredEvents"
              :key="event.uuid"
              :event="toCardEvent(event)"
              v-reveal="{ delay: index * 100 }"
              @click="selectEvent(event)"
            />
          </div>

          <!-- Pagination -->
          <div
            v-if="eventStore.totalPages > 1"
            class="flex items-center justify-center gap-3 pt-4 border-t border-gray-100"
          >
            <button
              @click="eventStore.prevPage()"
              :disabled="!eventStore.hasPrevPage"
              class="flex items-center gap-1.5 px-4 py-2 rounded-xl text-[9px] font-black uppercase tracking-widest transition-all duration-300 disabled:opacity-30 disabled:cursor-not-allowed enabled:hover:bg-gray-50 enabled:active:scale-95"
            >
              <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
                <path d="m15 18-6-6 6-6" />
              </svg>
              Précédent
            </button>

            <div class="flex items-center gap-1">
              <button
                v-for="p in eventStore.totalPages"
                :key="p"
                @click="goToPage(p - 1)"
                :class="[
                  'w-8 h-8 rounded-lg text-[10px] font-black transition-all duration-300',
                  eventStore.page === p - 1
                    ? 'bg-on-primary text-white shadow-xl scale-110'
                    : 'bg-white text-on-primary border border-gray-100 hover:border-primary/30',
                ]"
              >
                {{ p }}
              </button>
            </div>

            <button
              @click="eventStore.nextPage()"
              :disabled="!eventStore.hasNextPage"
              class="flex items-center gap-1.5 px-4 py-2 rounded-xl text-[9px] font-black uppercase tracking-widest transition-all duration-300 disabled:opacity-30 disabled:cursor-not-allowed enabled:hover:bg-gray-50 enabled:active:scale-95"
            >
              Suivant
              <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
                <path d="m9 18 6-6-6-6" />
              </svg>
            </button>
          </div>
        </div>
      </section>
    </main>

    <!-- Detail Page (Pro Style) -->
      <div v-else-if="activePage === 'detail-page' && eventStore.currentEvent" class="animate-rise bg-bg">
      <div class="relative min-h-[40vh] lg:min-h-[50vh] overflow-hidden">
        <div class="absolute inset-0 flex transition-transform duration-500 ease-out"
          :style="{ transform: `translateX(-${currentImageIndex * 100}%)` }">
          <template v-if="images.length > 0">
            <img v-for="(img, i) in images" :key="i"
              :src="img"
              :alt="eventStore.currentEvent.name"
              class="h-full w-full object-cover flex-shrink-0"
              style="min-width: 100%;"
            />
          </template>
          <img v-else
            src="https://images.pexels.com/photos/22555266/pexels-photo-22555266.jpeg?auto=compress&cs=tinysrgb&fit=crop&h=600&w=800"
            :alt="eventStore.currentEvent.name"
            class="h-full w-full object-cover flex-shrink-0"
            style="min-width: 100%;"
          />
        </div>

        <!-- Nav arrows -->
        <button v-if="images.length > 1" @click="prevImage"
          class="absolute left-4 top-1/2 -translate-y-1/2 z-20 grid h-10 w-10 place-items-center rounded-xl bg-white/10 backdrop-blur-xl border border-white/20 text-white transition hover:bg-white hover:text-black shadow-2xl">
          <svg class="h-4 w-4" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
            <path d="m15 18-6-6 6-6" />
          </svg>
        </button>
        <button v-if="images.length > 1" @click="nextImage"
          class="absolute right-4 top-1/2 -translate-y-1/2 z-20 grid h-10 w-10 place-items-center rounded-xl bg-white/10 backdrop-blur-xl border border-white/20 text-white transition hover:bg-white hover:text-black shadow-2xl">
          <svg class="h-4 w-4" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
            <path d="m9 18 6-6-6-6" />
          </svg>
        </button>

        <!-- Dots -->
        <div v-if="images.length > 1"
          class="absolute bottom-28 left-1/2 -translate-x-1/2 z-20 flex gap-1.5">
          <button v-for="(_, i) in images" :key="i" @click="currentImageIndex = i"
            :class="[
              'w-1.5 h-1.5 rounded-full transition-all duration-300',
              i === currentImageIndex ? 'bg-white w-4' : 'bg-white/40 hover:bg-white/60',
            ]" />
        </div>

        <div
          class="absolute inset-0 bg-gradient-to-t from-on-primary via-on-primary/20 to-transparent pointer-events-none"
        />

        <nav
          class="relative z-10 mx-auto flex max-w-[115rem] items-center justify-between px-4 py-4"
        >
          <button
            @click="activePage = 'home-page'"
            class="grid h-10 w-10 place-items-center rounded-xl bg-white/10 backdrop-blur-xl border border-white/10 text-white transition hover:bg-white hover:text-black shadow-2xl"
          >
            <svg
              class="h-4 w-4"
              fill="none"
              stroke="currentColor"
              stroke-width="3"
              viewBox="0 0 24 24"
            >
              <path d="m15 18-6-6 6-6" />
            </svg>
          </button>

          <div class="text-center text-white hidden md:block">
            <p class="text-[9px] font-black uppercase tracking-[0.5em] opacity-60">
              Détails Événement
            </p>
            <p class="mt-0.5 text-base font-black italic font-serif">Titan.TG</p>
          </div>

          <button
            class="grid h-10 w-10 place-items-center rounded-xl bg-white/10 backdrop-blur-xl border border-white/10 text-white transition hover:bg-red-500 hover:border-red-500 shadow-2xl"
          >
            <svg
              class="h-4 w-4"
              fill="none"
              stroke="currentColor"
              stroke-width="2.5"
              viewBox="0 0 24 24"
            >
              <path
                d="M20.8 4.6a5.4 5.4 0 0 0-7.6 0L12 5.8l-1.2-1.2a5.4 5.4 0 0 0-7.6 7.6L12 21l8.8-8.8a5.4 5.4 0 0 0 0-7.6Z"
              />
            </svg>
          </button>
        </nav>

        <div class="absolute bottom-0 left-0 w-full p-4 lg:p-8 text-white z-10">
          <div class="max-w-[105rem] mx-auto px-4 lg:px-8">
            <div class="flex items-center gap-2 mb-3">
              <span
                class="px-2.5 py-0.5 rounded-full bg-primary text-white text-[8px] font-black uppercase tracking-widest shadow-lg"
                >{{ eventStore.currentEvent.city || eventStore.currentEvent.category?.name || 'Événement' }}</span
              >
              <span
                class="px-2.5 py-0.5 rounded-full bg-white/10 backdrop-blur-md text-white text-[8px] font-black uppercase tracking-widest border border-white/10"
                >{{ formatDate(eventStore.currentEvent.startDateTime).month }} {{ formatDate(eventStore.currentEvent.startDateTime).day }}</span
              >
            </div>
            <h1
              class="text-2xl md:text-4xl lg:text-5xl font-black leading-[0.9] tracking-tighter italic uppercase mb-3"
            >
              {{ eventStore.currentEvent.name }}
            </h1>
            <p class="max-w-2xl text-sm font-medium text-white/70 leading-relaxed">
              {{ eventStore.currentEvent.description }}
            </p>
          </div>
        </div>
      </div>

      <!-- Interaction Section (Polls, etc) -->
      <div
        class="relative bg-bg rounded-t-2xl px-4 py-8 lg:px-10 border-t border-gray-100"
      >
        <div class="max-w-7xl mx-auto grid gap-6 lg:grid-cols-2">
          <div class="lg:order-1">
            <PollsSection :event="eventStore.currentEvent" />
          </div>
          <div class="lg:order-2">
            <TicketSection
              :event-tracking-id="eventStore.currentEvent.uuid"
            />
          </div>
        </div>
      </div>
    </div>

  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { useCategoryStore } from '@/stores/category'
import { useEventStore } from '@/stores/event'
import type { Event } from '@/interfaces/event'
import EventCard from '../components/events/EventCard.vue'
import PollsSection from '../components/events/PollSection.vue'
import TicketSection from '../components/events/TicketSection.vue'
import LoadingWave from '../components/LoadingWave.vue'

const router = useRouter()
const authStore = useAuthStore()
const eventStore = useEventStore()
const categoryStore = useCategoryStore()

const activePage = ref('home-page')
const searchQuery = ref('')
const selectedCategory = ref<string | null>(null)
const showFavorites = ref(false)
const currentImageIndex = ref(0)

const images = computed(() => eventStore.currentEvent?.images?.filter(Boolean) || [])

const categories = computed(() => {
  if (!categoryStore.categories) return []
  return categoryStore.categories.map((c) => ({
    name: c.name,
    active: selectedCategory.value === c.name,
  }))
})

const toggleFavoritesFilter = () => {
  if (!authStore.isAuthenticated) {
    router.push('/login')
    return
  }
  showFavorites.value = !showFavorites.value
  selectedCategory.value = null
}

const filteredEvents = computed(() => {
  let results = eventStore.events
  if (showFavorites.value) {
    results = results.filter((e) => e.isFavorite)
  }
  if (selectedCategory.value) {
    results = results.filter((e) => e.category?.name === selectedCategory.value)
  }
  if (searchQuery.value) {
    const q = searchQuery.value.toLowerCase()
    results = results.filter((e) => e.name.toLowerCase().includes(q))
  }
  return results
})

const selectEvent = (event: Event) => {
  eventStore.setCurrentEvent(event)
  activePage.value = 'detail-page'
  currentImageIndex.value = 0
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const prevImage = () => {
  if (currentImageIndex.value > 0) currentImageIndex.value--
}

const nextImage = () => {
  if (currentImageIndex.value < images.value.length - 1) currentImageIndex.value++
}

const selectCategory = (name: string | null) => {
  selectedCategory.value = selectedCategory.value === name ? null : name
}

const goToPage = (page: number) => {
  eventStore.fetchEvents(page)
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const months = ['JAN', 'FÉV', 'MAR', 'AVR', 'MAI', 'JUN', 'JUL', 'AOÛ', 'SEP', 'OCT', 'NOV', 'DÉC']

const formatDate = (dateStr: string) => {
  const d = new Date(dateStr)
  return {
    day: d.getDate().toString().padStart(2, '0'),
    month: months[d.getMonth()] || '???',
    time: `${d.getHours().toString().padStart(2, '0')}:00`,
    places: '',
  }
}

const toCardEvent = (event: Event) => ({
  id: event.uuid,
  title: event.name,
  organizer: event.organizerName,
  image: event.images?.[0] || 'https://images.pexels.com/photos/22555266/pexels-photo-22555266.jpeg?auto=compress&cs=tinysrgb&fit=crop&h=600&w=800',
  day: formatDate(event.startDateTime).day,
  month: formatDate(event.startDateTime).month,
  places: `${event.capacity} places`,
  time: `${formatDate(event.startDateTime).time} - ${formatDate(event.endDateTime).time}`,
  location: event.city || event.category?.name || '',
  description: event.description,
  isFavorite: event.isFavorite,
})

onMounted(() => {
  eventStore.fetchEvents(0, 12)
  categoryStore.getCategories()
})
</script>

<style scoped>
.scrollbar-hide::-webkit-scrollbar {
  display: none;
}
.scrollbar-hide {
  -ms-overflow-style: none;
  scrollbar-width: none;
}

@keyframes rise-in {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
.animate-rise {
  animation: rise-in 0.8s cubic-bezier(0.16, 1, 0.3, 1) both;
}
</style>
