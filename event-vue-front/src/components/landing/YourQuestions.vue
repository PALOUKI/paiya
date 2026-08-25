<template>
  <div ref="sectionRef" class="bg-[#FAFAFB] py-20 px-8 md:px-16 relative overflow-hidden font-sans border-t border-gray-100">
    <!-- Artistic Background Decor -->
    <div
      class="absolute bottom-0 right-0 w-1/2 h-full bg-secondary/5 -skew-x-12 translate-x-1/4 pointer-events-none"
    ></div>

    <section class="max-w-[95rem] mx-auto relative z-10 px-8 lg:px-16">
      <div class="grid grid-cols-1 lg:grid-cols-2 gap-12 items-start">
        <!-- Left Side - FAQ -->
        <div class="space-y-8">
          <div ref="headerRef" class="opacity-0">
            <span
              class="inline-flex items-center gap-2 bg-on-primary/5 text-on-primary text-[10px] font-bold uppercase tracking-[0.3em] px-6 py-2.5 rounded-full border border-on-primary/10 mb-6"
            >
              Assistance & Support
            </span>

            <h2
              class="text-3xl md:text-4xl font-extrabold text-on-primary leading-[1.1] tracking-tight italic"
            >
              Des Réponses À <br />
              <span class="text-primary underline decoration-primary/20 underline-offset-8"
                >Vos Questions.</span
              >
            </h2>
          </div>

          <!-- Accordion Container -->
          <div class="space-y-3">
            <div
              v-for="(faq, idx) in faqs"
              :key="faq.id"
              :ref="el => { if (el) faqRefs[idx] = el }"
              class="group bg-white rounded-[1.5rem] border border-gray-100 hover:border-primary overflow-hidden transition-all duration-500 opacity-0"
              :class="{ 'border-primary/30 ring-4 ring-primary/5': activeId === faq.id }"
            >
              <button
                @click="toggleAccordion(faq.id)"
                class="w-full flex items-center justify-between p-5 text-left focus:outline-none"
              >
                <span
                  :class="[
                    'text-base font-bold transition-colors duration-500',
                    activeId === faq.id ? 'text-primary' : 'text-on-primary/70',
                  ]"
                >
                  {{ faq.question }}
                </span>
                <div
                  :class="[
                    'w-8 h-8 rounded-full flex items-center justify-center border transition-all duration-500 shrink-0',
                    activeId === faq.id
                      ? 'bg-primary border-primary text-white rotate-180 shadow-lg shadow-primary/20'
                      : 'border-gray-100 text-on-primary/30',
                  ]"
                >
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path
                      stroke-linecap="round"
                      stroke-linejoin="round"
                      stroke-width="3"
                      d="M19 9l-7 7-7-7"
                    />
                  </svg>
                </div>
              </button>

              <div class="accordion-content" :class="{ open: activeId === faq.id }">
                <div class="px-5 pb-5 text-sm text-on-primary/50 font-medium leading-relaxed max-w-xl">
                  <template v-if="faq.id === 1">
                    {{ faq.answer }}
                    <a
                      href="https://wa.me/22893776222"
                      class="text-primary hover:underline font-bold ml-2"
                      >Nous contacter →</a
                    >
                  </template>
                  <template v-else>
                    {{ faq.answer }}
                  </template>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Right Side - Visual -->
        <div
          ref="rightRef"
          class="relative flex justify-center lg:justify-end items-center py-12"
        >
          <div
            class="relative w-[240px] h-[240px] md:w-[380px] md:h-[380px] flex items-center justify-center"
          >
            <div ref="glowRef" class="absolute inset-0 bg-primary/10 rounded-full blur-[100px] opacity-0 scale-0"></div>

            <div
              ref="outerRingRef"
              class="absolute inset-[-10%] rounded-[3rem] border border-gray-100 rotate-[-10deg] opacity-0 scale-0"
            ></div>
            <div
              ref="innerRingRef"
              class="absolute inset-[-5%] rounded-[3rem] border border-primary/5 rotate-[5deg] opacity-0 scale-0"
            ></div>

            <div ref="imageWrapperRef" class="relative z-20 transform hover:scale-105 transition-transform duration-700 opacity-0">
              <img src="@/assets/images/questions.svg" class="w-[300px] md:w-[420px] h-auto" alt="Questions" />
            </div>

            <div
              ref="bubbleRef"
              class="absolute top-1/4 -right-8 w-16 h-16 bg-white shadow-2xl border border-gray-100 rounded-[1.5rem] flex items-center justify-center opacity-0"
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
                  d="M8 10h.01M12 10h.01M16 10h.01M9 16H5a2 2 0 01-2-2V6a2 2 0 012-2h14a2 2 0 012 2v8a2 2 0 01-2 2h-5l-5 5v-5z"
                />
              </svg>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'

const sectionRef = ref<HTMLElement | null>(null)
const headerRef = ref<HTMLElement | null>(null)
const rightRef = ref<HTMLElement | null>(null)
const glowRef = ref<HTMLElement | null>(null)
const outerRingRef = ref<HTMLElement | null>(null)
const innerRingRef = ref<HTMLElement | null>(null)
const imageWrapperRef = ref<HTMLElement | null>(null)
const bubbleRef = ref<HTMLElement | null>(null)
const faqRefs = ref<HTMLElement[]>([])

const activeId = ref<number | null>(1)

const faqs = [
  {
    id: 1,
    question: 'Devenir Organisateur ?',
    answer:
      "Rejoignez notre réseau de partenaires et profitez d'outils de pointe pour booster votre billetterie.",
  },
  {
    id: 2,
    question: 'Billetterie en ligne ?',
    answer:
      "Aucune compétence technique n'est requise. Créez votre événement, nous gérons la sécurité et le flux.",
  },
  {
    id: 3,
    question: 'Délai de mise en ligne ?',
    answer:
      'Notre équipe modère et valide vos événements en moins de 24 heures pour une mise en vente rapide.',
  },
  {
    id: 4,
    question: 'Sécurité des votes ?',
    answer:
      'Chaque vote est authentifié par numéro unique, garantissant des résultats infalsifiables et transparents.',
  },
]

const toggleAccordion = (id: number) => {
  activeId.value = activeId.value === id ? null : id
}

onMounted(() => {
  const observer = new IntersectionObserver(
    (entries) => {
      if (entries[0].isIntersecting) {
        animateEntrance()
        observer.disconnect()
      }
    },
    { threshold: 0.1 }
  )
  if (sectionRef.value) observer.observe(sectionRef.value)
})

function animateEntrance() {
  const header = headerRef.value
  if (header) {
    header.animate(
      [
        { transform: 'translateY(-15px)', opacity: 0 },
        { transform: 'translateY(0)', opacity: 1 },
      ],
      { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
    )
  }

  setTimeout(() => animateSvgVisual(), 200)
  setTimeout(() => animateFaq(0), 600)
}

function animateSvgVisual() {
  const glow = glowRef.value
  if (glow) {
    glow.animate(
      [
        { transform: 'scale(0)', opacity: 0 },
        { transform: 'scale(1.5)', opacity: 0.4, offset: 0.6 },
        { transform: 'scale(1)', opacity: 1 },
      ],
      { duration: 800, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
    )
  }

  const outerRing = outerRingRef.value
  if (outerRing) {
    setTimeout(() => {
      outerRing.animate(
        [
          { transform: 'scale(0) rotate(-30deg)', opacity: 0 },
          { transform: 'scale(1.1) rotate(-5deg)', opacity: 0.8, offset: 0.6 },
          { transform: 'scale(1) rotate(-10deg)', opacity: 1 },
        ],
        { duration: 600, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' }
      )
    }, 100)
  }

  const innerRing = innerRingRef.value
  if (innerRing) {
    setTimeout(() => {
      innerRing.animate(
        [
          { transform: 'scale(0) rotate(20deg)', opacity: 0 },
          { transform: 'scale(1.1) rotate(2deg)', opacity: 0.8, offset: 0.6 },
          { transform: 'scale(1) rotate(5deg)', opacity: 1 },
        ],
        { duration: 600, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' }
      )
    }, 200)
  }

  const image = imageWrapperRef.value
  if (image) {
    setTimeout(() => {
      image.animate(
        [
          { transform: 'scale(0.3) rotate(-15deg)', opacity: 0 },
          { transform: 'scale(1.1) rotate(3deg)', opacity: 1, offset: 0.6 },
          { transform: 'scale(1) rotate(0deg)', opacity: 1 },
        ],
        { duration: 700, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' }
      )
    }, 300)
  }

  const bubble = bubbleRef.value
  if (bubble) {
    setTimeout(() => {
      bubble.animate(
        [
          { transform: 'translateY(20px) scale(0)', opacity: 0 },
          { transform: 'translateY(-5px) scale(1.1)', opacity: 1, offset: 0.7 },
          { transform: 'translateY(0) scale(1)', opacity: 1 },
        ],
        { duration: 500, easing: 'cubic-bezier(0.34, 1.56, 0.64, 1)', fill: 'forwards' }
      )
    }, 500)
  }
}

function animateFaq(idx: number) {
  const cards = faqRefs.value
  if (idx >= cards.length) return
  const card = cards[idx]
  if (!card) return
  card.animate(
    [
      { transform: 'translateX(-120px) translateY(40px) rotate(-5deg)', opacity: 0 },
      { transform: 'translateX(-60px) translateY(15px) rotate(-2deg)', offset: 0.5, opacity: 0.5 },
      { transform: 'translateX(0) translateY(0) rotate(0deg)', opacity: 1 },
    ],
    { duration: 600, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
  )
  setTimeout(() => animateFaq(idx + 1), 300)
}
</script>

<style scoped>
.accordion-content {
  max-height: 0;
  overflow: hidden;
  transition: all 0.5s cubic-bezier(0.16, 1, 0.3, 1);
  opacity: 0;
}
.accordion-content.open {
  max-height: 500px;
  opacity: 1;
}
</style>
