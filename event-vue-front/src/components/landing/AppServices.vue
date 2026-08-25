<template>
  <div
    ref="sectionRef"
    class="w-full bg-white pt-16 pb-4 px-8 md:px-16 overflow-hidden relative font-sans"
  >
    <!-- Subtle Background Decor -->
    <div
      class="absolute top-0 right-0 w-96 h-96 bg-primary/5 rounded-full blur-[120px] translate-x-1/2 -translate-y-1/2"
    ></div>

    <div class="max-w-[95rem] mx-auto relative z-10 px-8 lg:px-16">
      <div class="flex flex-col lg:flex-row items-center gap-12">
        <!-- Left Content -->
        <div ref="leftContentRef" class="w-full lg:w-1/2 opacity-0">
          <div class="mb-6">
            <span
              class="inline-flex items-center gap-2 bg-on-primary/5 text-on-primary text-[10px] font-bold uppercase tracking-[0.3em] px-6 py-2.5 rounded-full border border-on-primary/10"
            >
              <span class="w-2 h-2 rounded-full bg-primary"></span>
              Expertise Événementielle
            </span>
          </div>

          <h2
            class="text-3xl md:text-4xl font-extrabold text-on-primary leading-[1.1] mb-6 tracking-tight italic"
          >
            <span class="inline-block">Une Galaxie De </span>
            <br class="md:hidden" />
            <span
              class="inline-block mt-1 px-5 py-1.5 bg-gradient-to-r from-primary to-primary/80 text-white rounded-2xl shadow-lg"
              >Possibilités.</span
            >
          </h2>

          <p class="text-base text-on-primary/60 leading-relaxed mb-6 max-w-xl font-medium">
            Nous ne nous contentons pas de vendre des tickets. Nous créons l'infrastructure
            technologique qui permet aux moments forts d'exister. Simple, puissant, et
            incroyablement fluide.
          </p>

          <!-- Services Grid - Creative Scatter Layout -->
          <div ref="servicesGridRef" class="relative mb-6 opacity-0" style="min-height: 210px">
            <div
              v-for="(service, idx) in serviceList"
              :key="idx"
              class="group absolute px-4 py-5 sm:px-5 sm:py-6 rounded-[1.5rem] sm:rounded-[2rem] bg-white border border-gray-200 hover:border-primary hover:shadow-lg transition-all duration-300 cursor-default"
              :style="{
                width: idx === 0 || idx === 3 ? 'calc(55% - 0.5rem)' : 'calc(45% - 0.5rem)',
                top: idx < 2 ? '0' : 'auto',
                bottom: idx > 1 ? '0' : 'auto',
                left: idx === 0 || idx === 2 ? '0' : 'auto',
                right: idx === 1 || idx === 3 ? '0' : 'auto',
                transform:
                  idx === 0
                    ? 'rotate(-1deg)'
                    : idx === 2
                      ? 'rotate(1.5deg)'
                      : idx === 3
                        ? 'rotate(-0.5deg)'
                        : 'rotate(1deg)',
                zIndex: 10 - idx,
              }"
            >
              <div class="flex items-start gap-4">
                <div
                  class="w-10 h-10 rounded-xl bg-on-primary text-white flex items-center justify-center shrink-0 shadow-lg"
                  v-html="service.icon"
                ></div>
                <div>
                  <h3 class="text-base font-bold text-on-primary uppercase tracking-tight mb-1">
                    {{ service.name }}
                  </h3>
                  <p class="text-sm text-on-primary/50 font-medium">{{ service.desc }}</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Right Content -->
        <div
          ref="rightContentRef"
          class="w-full lg:w-1/2 relative flex justify-center lg:justify-end opacity-0"
        >
          <div class="relative">
            <div class="absolute -inset-4 bg-primary/5 rounded-[3rem] blur-xl -rotate-3"></div>
            <img
              ref="expertiseImgRef"
              src="@/assets/images/event_expertise.png"
              alt="Expertise"
              class="w-full h-auto max-w-md relative"
            />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const sectionRef = ref(null)
const leftContentRef = ref(null)
const servicesGridRef = ref(null)
const rightContentRef = ref(null)
const expertiseImgRef = ref(null)

const serviceList = [
  {
    name: 'Billetterie',
    desc: 'QR Code & Sécurité',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"/></svg>`,
  },
  {
    name: 'Vote en ligne',
    desc: 'Intégrité & Rapidité',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"/></svg>`,
  },
  {
    name: 'Gestion Event',
    desc: 'Panel Organisateur',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/></svg>`,
  },
  {
    name: 'Paiements',
    desc: 'Sécurité Maximale',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 10h18M7 15h1m4 0h1m-7 4h12a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>`,
  },
]

onMounted(() => {
  const el = sectionRef.value
  if (!el) return

  const observer = new IntersectionObserver(
    (entries) => {
      if (entries[0].isIntersecting) {
        animateAll()
      }
    },
    { threshold: 0.1 }
  )
  observer.observe(el)
})

function resetEl(el) {
  if (!el) return
  el.getAnimations().forEach(a => a.cancel())
  el.style.opacity = ''
  el.style.transform = ''
}

function animateAll() {
  resetEl(leftContentRef.value)
  resetEl(servicesGridRef.value)
  resetEl(rightContentRef.value)
  resetEl(expertiseImgRef.value)

  const grid2 = servicesGridRef.value
  if (grid2) {
    for (let i = 0; i < grid2.children.length; i++) {
      resetEl(grid2.children[i])
    }
  }

  const left = leftContentRef.value
  if (left) {
    left.animate(
      [
        { transform: 'translateY(30px)', opacity: 0 },
        { transform: 'translateY(0)', opacity: 1 },
      ],
      { duration: 600, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' },
    )
  }

  const grid = servicesGridRef.value
  if (grid) {
    setTimeout(() => {
      grid.animate([{ opacity: 0 }, { opacity: 1 }], {
        duration: 400,
        easing: 'ease-out',
        fill: 'forwards',
      })
      const cards = grid.children
      for (let i = 0; i < cards.length; i++) {
        animateServiceCard(cards[i], i)
      }
    }, 300)
  }

  const right = rightContentRef.value
  if (right) {
    setTimeout(() => {
      right.animate(
        [
          { opacity: 0 },
          { opacity: 1 },
        ],
        { duration: 300, easing: 'ease-out', fill: 'forwards' }
      )
    }, 500)
  }

  const img = expertiseImgRef.value
  if (img) {
    setTimeout(() => {
      img.animate(
        [
          { transform: 'rotateY(0deg) scale(1)' },
          { transform: 'rotateY(360deg) scale(1)', offset: 0.3 },
          { transform: 'rotateY(360deg) scale(1.25)', offset: 0.4 },
          { transform: 'rotateY(360deg) scale(1.25)', offset: 0.55 },
          { transform: 'rotateY(360deg) scale(1)', offset: 0.65 },
        ],
        { duration: 7000, easing: 'ease-in-out', fill: 'forwards', iterations: Infinity }
      )
    }, 600)
  }
}

function animateServiceCard(card, idx) {
  const delay = 500 + idx * 120
  setTimeout(() => {
    card.animate(
      [
        { transform: card.style.transform + ' scale(0.6)', opacity: 0 },
        { transform: card.style.transform + ' scale(1.05)', opacity: 1, offset: 0.6 },
        { transform: card.style.transform + ' scale(1)', opacity: 1 },
      ],
      { duration: 500, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' },
    )
  }, delay)
}
</script>
