<template>
  <article
    class="group animate-rise rounded-2xl bg-white border border-gray-100 overflow-hidden transition-all duration-500 hover:-translate-y-1 hover:shadow-[0_20px_40px_rgba(0,0,0,0.05)] cursor-pointer relative"
  >
    <div class="relative overflow-hidden aspect-[16/10]">
      <img
        :src="event.image"
        :alt="event.title"
        class="h-full w-full object-cover transition duration-700 group-hover:scale-110"
      />

      <div
        class="absolute inset-0 bg-gradient-to-t from-on-primary/60 to-transparent opacity-0 group-hover:opacity-100 transition-opacity duration-500"
      ></div>

      <div
        class="absolute top-3 left-3 rounded-xl bg-white/90 backdrop-blur-md px-2.5 py-1.5 text-center shadow-lg border border-white/20"
      >
        <span class="block text-base font-black text-on-primary leading-none">{{ event.day }}</span>
        <span class="text-[8px] font-black uppercase tracking-widest text-primary mt-0.5 block">{{
          event.month
        }}</span>
      </div>

      <button
        @click.stop="toggleFavorite"
        class="absolute top-3 right-3 grid h-9 w-9 place-items-center rounded-xl bg-white/10 backdrop-blur-xl border border-white/20 text-white transition-all hover:bg-white hover:text-red-500"
        type="button"
      >
        <svg
          class="h-4 w-4"
          :class="{ 'fill-red-500 stroke-red-500': event.isFavorite }"
          viewBox="0 0 24 24"
          fill="none"
          stroke="currentColor"
          stroke-width="2.5"
        >
          <path
            d="M20.8 4.6a5.4 5.4 0 0 0-7.6 0L12 5.8l-1.2-1.2a5.4 5.4 0 0 0-7.6 7.6L12 21l8.8-8.8a5.4 5.4 0 0 0 0-7.6Z"
          />
        </svg>
      </button>
    </div>

    <div class="p-4">
      <div class="flex items-center gap-2 mb-2">
        <span
          class="px-2.5 py-0.5 rounded-full bg-primary/5 text-primary text-[8px] font-black uppercase tracking-widest border border-primary/10"
        >
          {{ event.location }}
        </span>
      </div>

      <h3
        class="text-sm font-bold text-on-primary leading-tight tracking-tight mb-2 group-hover:text-primary transition-colors duration-300 italic"
      >
        {{ event.title }}
      </h3>

      <div class="flex flex-col gap-2">
        <div class="flex items-center gap-2 text-on-primary/40">
          <div
            class="w-6 h-6 rounded-xl bg-gray-50 flex items-center justify-center border border-gray-100"
          >
            <svg
              class="h-3 w-3"
              fill="none"
              stroke="currentColor"
              stroke-width="2.5"
              viewBox="0 0 24 24"
            >
              <circle cx="12" cy="12" r="10" />
              <path d="M12 6v6l4 2" />
            </svg>
          </div>
          <span class="text-[9px] font-bold uppercase tracking-widest">{{ event.time }}</span>
        </div>

        <div class="flex items-center justify-between pt-2 border-t border-gray-50">
          <div class="flex items-center gap-2">
            <div
              class="w-6 h-6 rounded-full border-2 border-white shadow-sm overflow-hidden bg-gray-100"
            >
              <img
                :src="`https://api.dicebear.com/9.x/avataaars/svg?seed=${event.organizer}`"
                alt="Organizer"
              />
            </div>
            <p class="text-[8px] font-black text-on-primary/60 uppercase tracking-widest">
              {{ event.organizer }}
            </p>
          </div>
          <div class="text-[8px] font-black text-primary uppercase tracking-widest">
            {{ event.places }}
          </div>
        </div>
      </div>
    </div>
  </article>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { useEventStore } from '@/stores/event'

interface CardEvent {
  id: string
  title: string
  organizer: string
  image: string
  day: string
  month: string
  places: string
  time: string
  location: string
  description: string
  isFavorite: boolean
}

const props = defineProps<{
  event: CardEvent
}>()

const router = useRouter()
const authStore = useAuthStore()
const eventStore = useEventStore()

const toggleFavorite = () => {
  if (!authStore.isAuthenticated) {
    router.push('/login')
    return
  }
  eventStore.toggleFavorite(props.event.id)
}
</script>
