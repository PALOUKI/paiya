<template>
  <div class="relative bg-bg overflow-hidden font-sans">
    <!-- Main Hero Container -->
    <div class="relative pt-32 pb-8 lg:pt-44 lg:pb-12 px-8 md:px-16">
      <!-- Background Abstract Art -->
      <div class="absolute inset-0 pointer-events-none overflow-hidden opacity-50">
        <!-- Ambient light -->
        <div
          class="absolute bottom-[-20%] right-[-10%] w-[70%] h-[70%] bg-primary/5 rounded-full blur-[120px]"
        ></div>
        <div
          class="absolute top-[-10%] left-[-10%] w-[50%] h-[50%] bg-secondary/5 rounded-full blur-[100px]"
        ></div>
      </div>

      <div class="relative z-10 max-w-[95rem] mx-auto px-8 lg:px-16">
        <div class="grid lg:grid-cols-2 gap-12 items-center">
          <!-- Left Content -->
          <div ref="leftContentRef" class="space-y-6 opacity-0">
            <div
              class="inline-flex items-center gap-3 px-4 py-2 rounded-full bg-primary/5 border border-primary/10 text-[10px] font-bold uppercase tracking-widest text-primary"
            >
              Plateforme Événementielle Pro
              <svg
                class="w-3 h-3 text-primary animate-pulse"
                fill="none"
                stroke="currentColor"
                viewBox="0 0 24 24"
              >
                <path
                  stroke-linecap="round"
                  stroke-linejoin="round"
                  stroke-width="2"
                  d="M17.657 18.657A8 8 0 016.343 7.343S7 9 9 10c0-2 .5-5 2.5-7 3 10 .5 15.5-5 17 7.5-2 12.5-7.5 12.5-12.5 0 3-1 7-3.5 11z"
                />
              </svg>
            </div>

            <h1
              class="text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary leading-[1.1] tracking-tight italic"
            >
              Faites <span class="text-primary">Vibrer</span> <br />
              Vos Événements.
            </h1>

            <p class="text-base text-on-primary/60 leading-relaxed max-w-xl font-medium">
              Une solution robuste et intuitive pour les organisateurs exigeants. Billetterie
              sécurisée, votes en temps réel et gestion simplifiée.
            </p>

            <div class="flex flex-wrap gap-4 pt-2">
              <router-link
                to="/events"
                class="px-6 py-3 bg-on-primary text-white font-bold uppercase tracking-widest rounded-2xl transition-all hover:bg-on-primary/90 hover:shadow-xl"
              >
                Explorez les Événements
              </router-link>
              <router-link
                to="/register"
                class="group relative px-6 py-3 border-2 border-primary text-primary font-bold uppercase tracking-widest rounded-2xl overflow-hidden transition-all duration-300"
              >
                <span class="relative z-10 group-hover:text-white transition-colors duration-300"
                  >Devenir Organisateur</span
                >
                <div
                  class="absolute inset-0 bg-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"
                ></div>
              </router-link>
            </div>

            <!-- Trust Badge -->
            <div class="pt-6 flex items-center gap-8 border-t border-gray-100 w-fit">
              <div>
                <div class="text-2xl font-bold text-on-primary italic">10k+</div>
                <div class="text-[9px] font-bold text-on-primary/40 uppercase tracking-widest">
                  Événements
                </div>
              </div>
              <div class="w-px h-8 bg-gray-200"></div>
              <div>
                <div class="text-2xl font-bold text-on-primary italic">4.9/5</div>
                <div class="flex text-primary gap-0.5 mt-1">
                  <svg v-for="i in 5" :key="i" class="w-2.5 h-2.5 fill-current" viewBox="0 0 20 20">
                    <path
                      d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"
                    />
                  </svg>
                </div>
              </div>
            </div>
          </div>

          <!-- Right Side: Immersive Visual -->
          <div
            class="relative flex justify-center lg:justify-end"
          >
            <div
              ref="circlesRef"
              class="relative w-[280px] h-[280px] sm:w-[340px] sm:h-[340px] md:w-[440px] md:h-[440px] lg:w-[500px] lg:h-[500px] flex items-center justify-center opacity-0"
              style="perspective: 800px"
            >
              <div class="absolute inset-0 rounded-full border-2 border-primary/30"></div>
              <div class="absolute inset-[14%] rounded-full border border-primary/10"></div>
              <div
                class="absolute inset-[16%] rounded-full border border-primary/40 border-dashed animate-[spin_30s_linear_infinite]"
              ></div>
              <div
                class="absolute inset-[12%] rounded-full bg-gradient-to-tr from-primary/10 to-secondary/5 blur-3xl"
              ></div>

              <div
                ref="dropWrapperRef"
                class="relative z-20 w-[240px] sm:w-[300px] md:w-[380px] lg:w-[440px] opacity-0"
              >
                <div
                  ref="imageContainerRef"
                  @mousemove="handleTilt"
                  @mouseleave="resetTilt"
                  class="cursor-pointer"
                  :style="{ transform: imageTilt, transition: isTilting ? 'none' : 'transform 0.5s ease-out' }"
                >
                  <img
                    src="@/assets/images/event_in_hand.png"
                    width="520" height="520"
                    class="w-full h-auto drop-shadow-[0_40px_40px_rgba(0,0,0,0.1)]"
                    alt="Mobile App"
                  />
                </div>
              </div>

              <div
                class="absolute top-[15%] right-0 md:right-4 w-20 h-20 bg-white/90 backdrop-blur-md rounded-[2rem] border border-gray-100 flex items-center justify-center shadow-2xl animate-bounce"
                style="animation-duration: 4s"
              >
                <svg
                  class="w-6 h-6 text-primary"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"
                  />
                </svg>
              </div>
              <div
                class="absolute bottom-[10%] right-8 md:right-16 w-16 h-16 bg-white/90 backdrop-blur-md rounded-[1.5rem] border border-gray-100 flex items-center justify-center shadow-2xl animate-bounce"
                style="animation-duration: 3s; animation-delay: 1s"
              >
                <svg
                  class="w-6 h-6 text-secondary"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M9 19V6l12-3v13M9 19c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zm12-3c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zM9 10l12-3"
                  />
                </svg>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted } from 'vue'

const imageContainerRef = ref<HTMLElement | null>(null)
const dropWrapperRef = ref<HTMLElement | null>(null)
const leftContentRef = ref<HTMLElement | null>(null)
const circlesRef = ref<HTMLElement | null>(null)
const tiltX = ref(0)
const tiltY = ref(0)
const isTilting = ref(false)
const windowWidth = ref(640)

function getBaseTranslate() {
  const x = windowWidth.value >= 640 ? '-5rem' : '-2.5rem'
  return `translate(${x}, -0.5rem) rotate(-2deg)`
}

const imageTilt = computed(() => {
  const base = getBaseTranslate()
  if (!isTilting.value) return base
  return `${base} rotateX(${tiltX.value}deg) rotateY(${tiltY.value}deg)`
})

function onResize() {
  windowWidth.value = window.innerWidth
}

function handleTilt(e: MouseEvent) {
  const el = imageContainerRef.value
  if (!el) return

  const rect = el.getBoundingClientRect()
  const centerX = rect.left + rect.width / 2
  const centerY = rect.top + rect.height / 2
  const mouseX = e.clientX - centerX
  const mouseY = e.clientY - centerY

  const maxAngle = 12
  tiltY.value = (mouseX / (rect.width / 2)) * maxAngle
  tiltX.value = -(mouseY / (rect.height / 2)) * maxAngle
  isTilting.value = true
}

function resetTilt() {
  isTilting.value = false
  tiltX.value = 0
  tiltY.value = 0
}

onMounted(() => {
  windowWidth.value = window.innerWidth
  window.addEventListener('resize', onResize)

  const observer = new IntersectionObserver(
    (entries) => {
      if (entries[0].isIntersecting) {
        animateLeft()
        observer.disconnect()
      }
    },
    { threshold: 0.1 }
  )

  if (leftContentRef.value) {
    observer.observe(leftContentRef.value)
  }
})

function animateLeft() {
  const left = leftContentRef.value
  if (!left) return
  left.animate(
    [
      { transform: 'translateX(-120px)', opacity: 0 },
      { transform: 'translateX(0)', opacity: 1 },
    ],
    { duration: 700, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
  )
  setTimeout(() => animateCircles(), 800)
}

function animateCircles() {
  const circles = circlesRef.value
  if (!circles) return
  circles.animate(
    [
      { transform: 'translateX(120px)', opacity: 0 },
      { transform: 'translateX(0)', opacity: 1 },
    ],
    { duration: 700, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
  )
  setTimeout(() => animateImage(), 700)
}

function animateImage() {
  const el = dropWrapperRef.value
  if (!el) return
  el.animate(
    [
      { transform: 'translateY(-180px) scale(0.5)', opacity: 0 },
      { transform: 'translateY(8px) scale(1.03)', opacity: 1, offset: 0.55 },
      { transform: 'translateY(-4px) scale(0.98)', offset: 0.75 },
      { transform: 'translateY(2px) scale(1)', offset: 0.9 },
      { transform: 'translate(0,0)', opacity: 1 },
    ],
    {
      duration: 1200,
      easing: 'cubic-bezier(0.22, 1, 0.36, 1)',
      fill: 'forwards',
    }
  )
}

onUnmounted(() => {
  window.removeEventListener('resize', onResize)
})
</script>

<style scoped></style>
