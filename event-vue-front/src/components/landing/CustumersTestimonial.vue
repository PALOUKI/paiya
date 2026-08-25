<template>
  <div
    ref="sectionRef"
    class="bg-white py-20 px-16 md:px-44 relative overflow-hidden font-sans border-t border-gray-50"
  >
    
    <div class="max-w-[115rem] mx-auto relative z-10">
      <!-- Badge -->
      <div ref="badgeRef" class="flex justify-center mb-8 opacity-0">
        <span
          class="inline-flex items-center gap-2 bg-on-primary/5 text-on-primary text-[10px] font-bold uppercase tracking-[0.3em] px-6 py-2.5 rounded-full border border-on-primary/10"
        >
          <span class="w-2 h-2 rounded-full bg-primary animate-pulse"></span>
          La Voix de la Communauté
        </span>
      </div>

      <!-- Title -->
      <h2
        ref="titleRef"
        class="text-center text-4xl md:text-5xl lg:text-6xl font-extrabold text-on-primary leading-[1.1] mb-20 tracking-tight italic opacity-0"
      >
        Ce Qu'ils
        <span class="text-primary underline decoration-primary/20 underline-offset-8">Disent</span>
        <br />
        De Nous.
      </h2>

      <!-- Slider Container -->
      <div ref="sliderRef" class="relative overflow-hidden w-full">
        <div
          class="flex transition-transform duration-700 ease-[cubic-bezier(0.16,1,0.3,1)]"
          :style="{ transform: `translateX(-${currentSlide * (100 / cardsPerView)}%)` }"
        >
          <!-- Testimonial Card -->
          <div
            v-for="(testimonial, index) in testimonials"
            :key="index"
            :ref="el => { if (el) cardRefs[index] = el }"
            class="flex-none px-4 opacity-0"
            :style="{ width: `${100 / cardsPerView}%` }"
          >
            <div
              class="h-full bg-gray-50/50 rounded-[1.5rem] p-4 sm:p-5 border border-gray-100 flex flex-col group hover:bg-white hover:border-primary/20 transition-all duration-500 relative overflow-hidden"
            >
              <!-- Top Quote Decor -->
              <div
                class="absolute top-4 right-4 text-primary/5 group-hover:text-primary/10 group-hover:scale-110 transition-all duration-700"
              >
                <svg class="w-8 h-8 fill-current" viewBox="0 0 24 24">
                  <path
                    d="M14.017 21v-7.391c0-5.704 3.731-9.57 8.983-10.609l.995 2.151c-2.432.917-3.995 3.638-3.995 5.849h4v10h-9.983zm-14.017 0v-7.391c0-5.704 3.748-9.57 9-10.609l.996 2.151c-2.433.917-3.996 3.638-3.996 5.849h3.983v10h-9.983z"
                  />
                </svg>
              </div>

              <!-- Avatar & Name -->
              <div class="flex items-center gap-3 mb-4 relative z-10">
                <div class="relative">
                  <img
                    :src="testimonial.avatar"
                    :alt="testimonial.name"
                    class="w-10 h-10 rounded-xl object-cover relative z-10 border-4 border-white"
                  />
                </div>
                <div>
                  <h3 class="text-sm font-bold text-on-primary tracking-tight">
                    {{ testimonial.name }}
                  </h3>
                  <div class="flex text-primary gap-0.5 mt-1">
                    <svg v-for="i in 5" :key="i" class="w-2.5 h-2.5 fill-current" viewBox="0 0 20 20">
                      <path
                        d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"
                      />
                    </svg>
                  </div>
                </div>
              </div>

              <!-- Content -->
              <p
                class="text-on-primary/60 text-sm font-medium leading-relaxed mb-4 flex-grow italic font-serif relative z-10"
              >
                "{{ testimonial.content }}"
              </p>
            </div>
          </div>
        </div>
      </div>

      <!-- Navigation Custom Dots -->
      <div class="flex justify-center items-center gap-4 mt-12">
        <button
          v-for="(_, index) in totalDots"
          :key="index"
          @click="currentSlide = index"
          class="group relative h-4 flex items-center justify-center transition-all duration-500"
          :style="{ width: currentSlide === index ? '48px' : '16px' }"
        >
          <div
            :class="[
              'h-1.5 rounded-full transition-all duration-500',
              currentSlide === index
                ? 'w-full bg-on-primary'
                : 'w-1.5 bg-gray-200 group-hover:bg-gray-400',
            ]"
          ></div>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'

const sectionRef = ref(null)
const badgeRef = ref(null)
const titleRef = ref(null)
const sliderRef = ref(null)
const cardRefs = ref([])

const testimonials = [
  {
    name: 'Enock JOHNSON',
    avatar: 'https://api.dicebear.com/9.x/avataaars/svg?seed=Enock',
    content:
      'Une plateforme exceptionnelle qui a transformé notre façon d\'organiser des événements.',
  },
  {
    name: 'Eli AYIM',
    avatar: 'https://api.dicebear.com/9.x/avataaars/svg?seed=Eli',
    content:
      'Une plateforme exceptionnelle qui a transformé notre façon d\'organiser des événements.',
  },
  {
    name: 'Sarah KOFFI',
    avatar: 'https://api.dicebear.com/9.x/avataaars/svg?seed=Sarah',
    content:
      'Une plateforme exceptionnelle qui a transformé notre façon d\'organiser des événements.',
  },
  {
    name: 'Marc DOSSOU',
    avatar: 'https://api.dicebear.com/9.x/avataaars/svg?seed=Marc',
    content:
      'Une plateforme exceptionnelle qui a transformé notre façon d\'organiser des événements.',
  },
  {
    name: 'Grace AMOUSSOU',
    avatar: 'https://api.dicebear.com/9.x/avataaars/svg?seed=Grace',
    content:
      'Une plateforme exceptionnelle qui a transformé notre façon d\'organiser des événements.',
  },
]

const currentSlide = ref(0)
const windowWidth = ref(typeof window !== 'undefined' ? window.innerWidth : 1200)

const cardsPerView = computed(() => {
  if (windowWidth.value < 640) return 1
  if (windowWidth.value < 1024) return 2
  return 3
})

const totalDots = computed(() => testimonials.length - cardsPerView.value + 1)

const handleResize = () => {
  windowWidth.value = window.innerWidth
  if (currentSlide.value >= totalDots.value) currentSlide.value = totalDots.value - 1
}

let autoSlide = null

onMounted(() => {
  window.addEventListener('resize', handleResize)

  const observer = new IntersectionObserver(
    (entries) => {
      if (entries[0].isIntersecting) {
        animateEntrance()
        observer.disconnect()
      }
    },
    { threshold: 0.15 }
  )
  if (sectionRef.value) observer.observe(sectionRef.value)
})

function animateEntrance() {
  const badge = badgeRef.value
  if (badge) {
    badge.animate(
      [
        { transform: 'translateY(-15px)', opacity: 0 },
        { transform: 'translateY(0)', opacity: 1 },
      ],
      { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
    )
  }

  const title = titleRef.value
  if (title) {
    setTimeout(() => {
      title.animate(
        [
          { transform: 'translateY(-15px)', opacity: 0 },
          { transform: 'translateY(0)', opacity: 1 },
        ],
        { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
      )
    }, 300)
  }

  setTimeout(() => animateCards(0), 700)

  autoSlide = setInterval(() => {
    currentSlide.value = (currentSlide.value + 1) % totalDots.value
  }, 8000)
}

function animateCards(idx) {
  const cards = cardRefs.value
  if (idx >= cards.length) return
  const card = cards[idx]
  if (!card) return
  card.animate(
    [
      { transform: 'translateY(30px) scale(0.9)', opacity: 0 },
      { transform: 'translateY(0) scale(1)', opacity: 1 },
    ],
    { duration: 500, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' }
  )
  setTimeout(() => animateCards(idx + 1), 150)
}

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  if (autoSlide) clearInterval(autoSlide)
})
</script>
