<template>
  <section id="a-propos" ref="sectionRef" class="px-8 md:px-16 py-16 bg-white relative overflow-hidden">
    <div class="max-w-[105rem] mx-auto px-8 lg:px-16">
      <div ref="headerRef" class="text-center max-w-3xl mx-auto mb-16 opacity-0">
        <div class="inline-block px-4 py-1.5 rounded-full bg-on-primary/5 text-on-primary text-[10px] font-black uppercase tracking-[0.3em] mb-4 border border-on-primary/10">
          Notre Histoire
        </div>
        <h2 class="text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary leading-[1.1] tracking-tight">
          Plus qu'une plateforme,<br class="md:hidden" />
          <span class="text-primary">une expérience</span>
        </h2>
        <p class="mt-4 text-base text-on-primary/50 font-medium leading-relaxed max-w-2xl mx-auto">
          Titan Event est née d'une vision : créer l'infrastructure technologique qui permet aux émotions
          de se rencontrer. Nous connectons les organisateurs d'événements à leur public, en simplifiant
          chaque étape — de la billetterie à l'expérience sur place.
        </p>
      </div>

      <div
        ref="carouselRef"
        class="flex items-center justify-center gap-4 md:gap-6 max-w-4xl mx-auto opacity-0"
        style="perspective: 1200px"
        @mouseenter="paused = true"
        @mouseleave="paused = false"
      >
        <div
          v-for="(value, i) in values"
          :key="i"
          :ref="el => { if (el) cardRefs[i] = el as HTMLElement }"
          class="relative rounded-2xl overflow-hidden p-6 cursor-pointer"
          :class="{
            'bg-on-primary/5 z-10': isPrev(i),
            'bg-secondary/5 z-30 shadow-md': isActive(i),
            'bg-on-primary/5 z-10': isNext(i),
          }"
          :style="getCardStyle(i)"
          @mousemove="e => handleTilt(i, e)"
          @mouseleave="resetTilt"
        >
          <h3 class="font-extrabold text-on-primary mb-3 tracking-tight"
            :class="isActive(i) ? 'text-lg' : 'text-sm'"
          >
            {{ value.title }}
          </h3>
          <p class="font-medium leading-relaxed"
            :class="isActive(i) ? 'text-sm text-on-primary/60' : 'text-xs text-on-primary/40'"
          >
            {{ value.description }}
          </p>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'

const active = ref(0)
const paused = ref(false)
const cardRefs = ref<HTMLElement[]>([])
const sectionRef = ref<HTMLElement | null>(null)
const headerRef = ref<HTMLElement | null>(null)
const carouselRef = ref<HTMLElement | null>(null)
const tiltX = ref(0)
const tiltY = ref(0)
const isTilting = ref(false)
const tiltCardIndex = ref(-1)
let interval: ReturnType<typeof setInterval> | null = null

const values = [
  {
    title: 'Vision',
    description:
      "Rendre chaque événement inoubliable en offrant aux organisateurs les outils dont ils ont besoin pour se concentrer sur l'essentiel : créer des moments uniques.",
  },
  {
    title: 'Accessibilité',
    description:
      "Une plateforme pensée pour l'Afrique et le monde, accessible depuis n'importe quel appareil, pour que chacun puisse participer à la vie culturelle et événementielle.",
  },
  {
    title: 'Communauté',
    description:
      "Nous croyons en la force du collectif. Organisateurs, artistes et participants forment une communauté qui grandit ensemble autour d'événements mémorables.",
  },
]

function isActive(i: number) {
  return i === active.value
}

function isPrev(i: number) {
  return i === (active.value - 1 + 3) % 3
}

function isNext(i: number) {
  return i === (active.value + 1) % 3
}

function handleTilt(i: number, e: MouseEvent) {
  const el = cardRefs.value[i]
  if (!el) return
  const rect = el.getBoundingClientRect()
  const centerX = rect.left + rect.width / 2
  const centerY = rect.top + rect.height / 2
  const mouseX = e.clientX - centerX
  const mouseY = e.clientY - centerY
  const maxAngle = 10
  tiltY.value = (mouseX / (rect.width / 2)) * maxAngle
  tiltX.value = -(mouseY / (rect.height / 2)) * maxAngle
  tiltCardIndex.value = i
  isTilting.value = true
}

function resetTilt() {
  isTilting.value = false
  tiltX.value = 0
  tiltY.value = 0
  tiltCardIndex.value = -1
}

function getCardStyle(i: number) {
  const isTilted = isTilting.value && tiltCardIndex.value === i
  const tiltStr = isTilted ? ` rotateX(${tiltX.value}deg) rotateY(${tiltY.value}deg)` : ''
  const transStyle = isTilted ? 'none' : 'all 0.7s ease-in-out'

  if (isActive(i)) {
    return {
      transform: `scale(1.25) translateY(-0.5rem)${tiltStr}`,
      filter: 'none',
      opacity: 1,
      transition: transStyle,
    }
  }
  if (isPrev(i)) {
    return {
      transform: `translateX(-40%) rotate(-15deg) scale(1)${tiltStr}`,
      filter: 'blur(1px)',
      opacity: 0.7,
      transition: transStyle,
    }
  }
  if (isNext(i)) {
    return {
      transform: `translateX(40%) rotate(15deg) scale(1)${tiltStr}`,
      filter: 'blur(1px)',
      opacity: 0.7,
      transition: transStyle,
    }
  }
  return {}
}

function next() {
  active.value = (active.value + 1) % 3
}

onMounted(() => {
  interval = setInterval(() => {
    if (!paused.value) next()
  }, 3000)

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
  const header = headerRef.value
  if (header) {
    header.animate(
      [
        { transform: 'translateY(30px)', opacity: 0 },
        { transform: 'translateY(0)', opacity: 1 },
      ],
      { duration: 600, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
    )
  }

  const carousel = carouselRef.value
  if (carousel) {
    setTimeout(() => {
      carousel.animate(
        [
          { transform: 'translateY(20px) scale(0.95)', opacity: 0 },
          { transform: 'translateY(0) scale(1)', opacity: 1 },
        ],
        { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
      )
    }, 400)
  }
}

onUnmounted(() => {
  if (interval) clearInterval(interval)
})
</script>