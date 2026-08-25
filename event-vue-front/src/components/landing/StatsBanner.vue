<template>
  <div ref="sectionRef" class="px-8 md:px-16 py-12 font-sans">
    <div
      class="relative max-w-[115rem] mx-auto grid grid-cols-2 lg:grid-cols-4 gap-8"
    >
      <div v-for="(stat, idx) in stats" :key="idx" class="text-center group">
        <div class="mb-2 relative inline-block">
          <div
            class="text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary tracking-tighter group-hover:text-primary transition-colors duration-500 italic"
          >
            {{ counted[idx] }}<span class="text-primary not-italic">{{ stat.suffix }}</span>
          </div>
        </div>
        <p
          class="text-[10px] font-bold text-on-primary/40 uppercase tracking-[0.4em] leading-snug"
        >
          {{ stat.label }}
        </p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'

const sectionRef = ref<HTMLElement | null>(null)
const counted = ref<string[]>(['0', '0', '0', '0'])
let observer: IntersectionObserver | null = null
let animationId: number | null = null
let hasAnimated = false

const stats = [
  { value: 1000, suffix: '+', label: 'Événements Créés' },
  { value: 20, suffix: 'k', label: 'Tickets Émis' },
  { value: 8, suffix: 'k', label: 'Membres Actifs' },
  { value: 95, suffix: '%', label: 'Satisfaction' },
]

function animateCount(duration = 2000) {
  const targets = stats.map(s => s.value)
  const start = performance.now()

  function tick(now: number) {
    const elapsed = now - start
    const progress = Math.min(elapsed / duration, 1)
    const eased = 1 - Math.pow(1 - progress, 3)

    for (let i = 0; i < targets.length; i++) {
      const current = Math.floor(eased * targets[i])
      counted.value[i] = current.toString()
    }

    if (progress < 1) {
      animationId = requestAnimationFrame(tick)
    }
  }

  animationId = requestAnimationFrame(tick)
}

onMounted(() => {
  observer = new IntersectionObserver(
    ([entry]) => {
      if (entry.isIntersecting && !hasAnimated) {
        hasAnimated = true
        animateCount()
        if (observer) observer.disconnect()
      }
    },
    { threshold: 0.3 }
  )

  if (sectionRef.value) observer.observe(sectionRef.value)
})

onUnmounted(() => {
  if (observer) observer.disconnect()
  if (animationId) cancelAnimationFrame(animationId)
})
</script>