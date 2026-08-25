<template>
  <section ref="sectionRef" class="pt-8 pb-24 px-8 md:px-16 font-sans">
    <!-- Hero Card Container (Light Pro Version) -->
    <div
      class="relative max-w-[115rem] mx-auto bg-white rounded-[3rem] overflow-hidden border border-gray-100"
    >
      <!-- Background Artistic Accents (Subtle Light) -->
      <div class="absolute inset-0 pointer-events-none opacity-30">
        <div
          class="absolute top-[-20%] right-[-10%] w-[70%] h-[140%] bg-gradient-to-br from-primary/10 via-secondary/5 to-transparent rotate-[-15deg] blur-[80px]"
        ></div>
        <div
          class="absolute bottom-[-10%] left-[-10%] w-[40%] h-[60%] bg-primary/5 rounded-full blur-[100px]"
        ></div>
      </div>

      <div class="max-w-7xl mx-auto relative z-10 p-8 md:p-12">
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-12 items-center">
          <!-- Left Content -->
          <div ref="leftRef" class="text-on-primary opacity-0">
            <span
              class="inline-flex items-center gap-2 bg-on-primary/5 text-on-primary text-[10px] font-bold uppercase tracking-[0.3em] px-6 py-2.5 rounded-full border border-on-primary/10 mb-6"
            >
              <span class="w-2 h-2 rounded-full bg-primary animate-pulse"></span>
              L'Application Officielle
            </span>

            <h2
              class="text-3xl md:text-4xl lg:text-5xl font-bold leading-[1.1] mb-6 tracking-tight italic"
            >
              Vivez Le <span class="text-primary">Direct</span> <br />
              Partout.
            </h2>

            <p class="text-on-primary/50 text-base leading-relaxed mb-8 max-w-lg font-medium">
              Achetez, votez et gérez vos événements depuis votre poche. Une expérience robuste
              optimisée pour ne plus jamais rien rater.
            </p>

            <!-- Store Buttons -->
            <div ref="buttonsRef" class="flex flex-wrap gap-4 opacity-0">
              <a
                v-for="store in stores"
                :key="store.name"
                :href="store.url"
                target="_blank"
                class="group bg-on-primary text-white px-6 py-3 rounded-2xl flex items-center gap-4 hover:bg-on-primary/90 hover:shadow-2xl hover:-translate-y-1 transition-all duration-300"
              >
                <span
                  v-html="store.icon"
                  class="text-white group-hover:text-primary transition-colors"
                ></span>
                <div class="text-left border-l border-white/10 pl-4">
                  <div class="text-[9px] font-bold uppercase tracking-widest opacity-40">
                    Disponible sur
                  </div>
                  <div class="text-sm font-bold tracking-tight">{{ store.name }}</div>
                </div>
              </a>
            </div>
          </div>

          <!-- Right Content - 3D Mockup -->
          <div class="relative flex justify-center lg:justify-end">
            <div ref="phoneContainerRef" class="phone-container relative opacity-0">
              <div class="absolute inset-0 bg-primary/10 rounded-full blur-[100px]"></div>
              <div class="absolute inset-[-10%] rounded-full border border-gray-100"></div>
              <div
                class="absolute inset-[-5%] rounded-full border border-primary/5 border-dashed animate-[spin_40s_linear_infinite]"
              ></div>
              <div
                class="phone-3d w-[200px] md:w-[260px] transform transition-all duration-700 hover:rotate-0 hover:scale-105"
              >
                <div
                  class="rounded-[2.5rem] overflow-hidden"
                >
                  <img src="@/assets/images/event.png" alt="App Preview" class="w-full h-auto" />
                </div>
              </div>
              <div
                ref="bubbleRef"
                class="absolute -left-12 top-1/4 bg-white p-3 rounded-2xl shadow-2xl border border-gray-50 opacity-0"
              >
                <div
                  class="text-[9px] font-black text-on-primary uppercase tracking-widest flex items-center gap-2"
                >
                  <div
                    class="w-2 h-2 rounded-full bg-emerald-500 shadow-[0_0_10px_rgba(16,185,129,0.5)]"
                  ></div>
                  <svg
                    class="w-4 h-4 text-primary"
                    fill="none"
                    stroke="currentColor"
                    viewBox="0 0 24 24"
                  >
                    <path
                      stroke-linecap="round"
                      stroke-linejoin="round"
                      stroke-width="3"
                      d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"
                    />
                  </svg>
                  Live Voting
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const sectionRef = ref(null)
const leftRef = ref(null)
const buttonsRef = ref(null)
const phoneContainerRef = ref(null)
const bubbleRef = ref(null)

const stores = [
  {
    name: 'App Store',
    icon: `<svg class="w-6 h-6" viewBox="0 0 24 24" fill="currentColor"><path d="M17.05 20.28c-.98.95-2.05.8-3.08.35-1.09-.46-2.09-.48-3.24 0-1.44.62-2.2.44-3.06-.35C2.79 15.25 3.51 7.59 9.05 7.31c1.35.07 2.29.74 3.08.8 1.18-.24 2.31-.93 3.57-.84 1.51.12 2.65.72 3.4 1.8-3.12 1.87-2.38 5.98.48 7.13-.57 1.5-1.31 2.99-2.54 4.09zM12.03 7.25c-.15-2.23 1.66-4.07 3.74-4.25.29 2.58-2.34 4.5-3.74 4.25z"/></svg>`,
    url: '#',
  },
  {
    name: 'Google Play',
    icon: `<svg class="w-6 h-6" viewBox="0 0 24 24" fill="currentColor"><path d="M3.609 1.814L13.792 12 3.61 22.186a.996.996 0 0 1-.61-.92V2.734a1 1 0 0 1 .609-.92zm10.89 10.893l2.302 2.302-10.937 6.333 8.635-8.635zm3.199-3.199l2.807 1.626a1 1 0 0 1 0 1.732l-2.807 1.626L15.206 12l2.492-2.492zM5.864 2.658L16.8 8.99l-2.302 2.302-8.634-8.634z"/></svg>`,
    url: '#',
  },
]

onMounted(() => {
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
  const left = leftRef.value
  if (left) {
    left.animate(
      [
        { transform: 'translateY(30px)', opacity: 0 },
        { transform: 'translateY(0)', opacity: 1 },
      ],
      { duration: 600, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
    )
  }

  setTimeout(() => {
    const buttons = buttonsRef.value
    if (buttons) {
      buttons.animate(
        [
          { transform: 'translateY(20px)', opacity: 0 },
          { transform: 'translateY(0)', opacity: 1 },
        ],
        { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
      )
    }
  }, 400)

  setTimeout(() => {
    const phone = phoneContainerRef.value
    if (phone) {
      phone.animate(
        [
          { transform: 'rotateY(720deg) rotateX(0deg) scale(0.3)', opacity: 0 },
          { transform: 'rotateY(0deg) rotateX(5deg) scale(1.03)', opacity: 1, offset: 0.55 },
          { transform: 'rotateY(-5deg) rotateX(5deg) scale(0.98)', offset: 0.75 },
          { transform: 'rotateY(2deg) rotateX(5deg) scale(1)', offset: 0.9 },
          { transform: 'rotateY(-20deg) rotateX(5deg) scale(1)', opacity: 1 },
        ],
        { duration: 1500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
      )
    }
  }, 600)

  setTimeout(() => {
    const bubble = bubbleRef.value
    if (bubble) {
      bubble.animate(
        [
          { transform: 'scale(0)', opacity: 0 },
          { transform: 'scale(1.15)', opacity: 1, offset: 0.6 },
          { transform: 'scale(1)', opacity: 1 },
        ],
        { duration: 500, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' }
      )
    }
  }, 1200)
}
</script>

<style scoped>
.phone-container {
  perspective: 2000px;
}

.phone-3d {
  transform-style: preserve-3d;
}
</style>
