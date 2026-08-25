<template>
  <div class="bg-white pt-6 pb-24 px-8 md:px-16 relative overflow-hidden font-sans border-t border-gray-50">
    <div class="max-w-[85rem] mx-auto relative z-10">
      <div class="flex justify-center mb-6" v-reveal>
        <span
          class="inline-flex items-center gap-2 bg-on-primary/5 text-on-primary text-[10px] font-bold uppercase tracking-[0.3em] px-6 py-2.5 rounded-full border border-on-primary/10"
        >
          Parcours Utilisateur
        </span>
      </div>

      <div class="text-center mb-14" v-reveal="{ delay: 100 }">
        <h2
          class="inline text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary leading-[1.1] tracking-tight italic"
        >
          Trois Étapes Vers <br class="md:hidden" />
        </h2>
        <span
          class="inline-block mt-2 md:mt-0 px-5 py-1.5 bg-on-primary text-white text-3xl md:text-4xl lg:text-5xl font-extrabold leading-[1.1] tracking-tight italic rounded-xl -rotate-1"
        >
          L'Exceptionnel.
        </span>
      </div>

      <div class="relative">
        <div class="hidden lg:block absolute top-1/2 left-[8%] right-[8%] h-px bg-gradient-to-r from-transparent via-gray-200 to-transparent -translate-y-1/2"></div>

        <div ref="cardsContainerRef" class="grid grid-cols-1 lg:grid-cols-3 gap-6 lg:gap-4">
          <div
            v-for="(step, idx) in steps"
            :key="idx"
            class="group relative opacity-0"
          >
            <!-- Arrow connector (desktop) -->
            <div v-if="idx < steps.length - 1" class="hidden lg:flex absolute top-1/2 -right-3 z-20 -translate-y-1/2">
              <svg class="w-6 h-6 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                <path d="M5 12h14M13 5l7 7-7 7"/>
              </svg>
            </div>

            <div
              class="relative flex flex-col items-start text-left px-7 py-8 rounded-2xl bg-white border border-gray-100 transition-all duration-300 group-hover:border-primary overflow-hidden"
            >
              <!-- Large number background -->
              <div class="absolute -top-1 right-4 text-[120px] font-black leading-none text-on-primary/[0.04] pointer-events-none italic">
                {{ String(idx + 1).padStart(2, '0') }}
              </div>

              <div class="flex items-center gap-4 mb-5">
                <!-- Icon -->
                <div
                  class="w-14 h-14 rounded-xl bg-on-primary text-white flex items-center justify-center shrink-0 relative z-10"
                  v-html="step.icon"
                ></div>
              </div>

              <h3 class="text-xl font-extrabold text-on-primary mb-2 tracking-tight italic relative z-10">
                {{ step.title }}
              </h3>

              <p class="text-on-primary/50 font-medium leading-relaxed text-sm relative z-10">
                {{ step.desc }}
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="absolute top-1/3 left-0 w-72 h-72 bg-primary/5 rounded-full blur-[120px] -translate-x-1/2 pointer-events-none"></div>
    <div class="absolute bottom-0 right-0 w-80 h-80 bg-secondary/5 rounded-full blur-[120px] translate-x-1/3 pointer-events-none"></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const cardsContainerRef = ref(null)

const steps = [
  {
    title: 'Découvrez',
    desc: "Explorez une sélection exclusive d'événements qui vous correspondent vraiment.",
    icon: `<svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>`,
  },
  {
    title: 'Réservez',
    desc: 'Obtenez vos accès en quelques secondes avec notre billetterie 100% sécurisée.',
    icon: `<svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"/></svg>`,
  },
  {
    title: 'Vibrez',
    desc: "Vivez l'instant présent et participez aux votes en direct au rythme de la passion.",
    icon: `<svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19V6l12-3v13M9 19c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zm12-3c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zM9 10l12-3"/></svg>`,
  },
]

onMounted(() => {
  const cardsEl = cardsContainerRef.value
  if (!cardsEl) return

  const observer = new IntersectionObserver(
    (entries) => {
      if (entries[0].isIntersecting) {
        const cardNodes = cardsEl.children
        animateCards(cardNodes, 0)
        observer.disconnect()
      }
    },
    { threshold: 0.15 }
  )

  observer.observe(cardsEl)
})

function animateCards(cards, idx) {
  if (idx >= cards.length) return
  const card = cards[idx]
  card.animate(
    [
      { transform: 'translateX(250px) translateY(-80px) rotate(20deg) scale(0.7)', opacity: 0 },
      { transform: 'translateX(160px) translateY(30px) rotate(-8deg) scale(0.85)', offset: 0.3, opacity: 0.4 },
      { transform: 'translateX(60px) translateY(-15px) rotate(4deg) scale(0.95)', offset: 0.6, opacity: 0.8 },
      { transform: 'translateX(0) translateY(0) rotate(0deg) scale(1)', opacity: 1 },
    ],
    { duration: 900, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
  )
  setTimeout(() => animateCards(cards, idx + 1), 600)
}
</script>
