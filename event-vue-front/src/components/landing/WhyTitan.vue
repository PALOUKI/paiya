<template>
  <div ref="sectionRef" class="bg-[#F8FAFC] pt-6 pb-24 px-8 md:px-16 relative overflow-hidden font-sans">
    <div
      class="absolute top-0 right-0 w-1/3 h-full bg-primary/5 -skew-x-12 translate-x-1/2 pointer-events-none"
    ></div>

    <div ref="badgeRef" class="flex justify-center mb-6 opacity-0">
      <span
        class="inline-flex items-center gap-2 bg-on-primary/5 text-on-primary text-[10px] font-bold uppercase tracking-[0.3em] px-6 py-2.5 rounded-full border border-on-primary/10"
      >
        L'Innovation au Sommet
      </span>
    </div>

    <div ref="headerRef" class="text-center mb-14 opacity-0">
      <div class="flex flex-wrap items-baseline justify-center gap-3">
        <h2
          class="text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary leading-[1.1] tracking-tight italic"
        >
          La puissance
        </h2>
        <span
          class="inline-block px-5 py-1.5 bg-gradient-to-r from-primary to-primary/80 text-white rounded-2xl shadow-lg text-3xl md:text-4xl lg:text-5xl font-extrabold leading-[1.1] tracking-tight italic"
        >
          d'une plateforme
        </span>
      </div>
      <p class="mt-3 text-base text-on-primary/50 font-medium max-w-xl mx-auto">
        Chaque fonctionnalité pensée pour faire de votre événement un succès.
      </p>
    </div>

    <div class="relative max-w-[95rem] mx-auto z-10 px-8 lg:px-16">
      <!-- Gallery Grid -->
      <div ref="gridRef" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5 lg:gap-4">
        <!-- Card 1 - Hero 2x2 -->
        <div
          class="md:col-span-2 lg:col-span-2 lg:row-span-2 relative bg-white rounded-2xl border border-gray-100 hover:border-primary transition-all duration-300 overflow-hidden opacity-0"
        >
          <div class="p-6 sm:p-8 flex flex-col h-full">
            <div
              class="w-12 h-12 rounded-xl bg-on-primary text-white flex items-center justify-center mb-5 shadow-lg"
              v-html="features[0].icon"
            ></div>
            <h3 class="text-xl font-extrabold text-on-primary mb-3 tracking-tight italic">
              {{ features[0].title }}
            </h3>
            <p class="text-on-primary/50 text-sm font-medium leading-relaxed">
              {{ features[0].desc }}
            </p>
            <ul class="mt-4 space-y-2.5 flex-1">
              <li class="flex items-start gap-2.5 text-sm text-on-primary/60">
                <span class="mt-0.5 w-4 h-4 rounded-full bg-primary/10 text-primary flex items-center justify-center flex-shrink-0">
                  <svg class="w-2.5 h-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                </span>
                Jusqu'à 10 000 réservations simultanées
              </li>
              <li class="flex items-start gap-2.5 text-sm text-on-primary/60">
                <span class="mt-0.5 w-4 h-4 rounded-full bg-primary/10 text-primary flex items-center justify-center flex-shrink-0">
                  <svg class="w-2.5 h-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                </span>
                Paiement sécurisé Stripe &amp; Orange Money
              </li>
              <li class="flex items-start gap-2.5 text-sm text-on-primary/60">
                <span class="mt-0.5 w-4 h-4 rounded-full bg-primary/10 text-primary flex items-center justify-center flex-shrink-0">
                  <svg class="w-2.5 h-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                </span>
                Génération automatique de tickets PDF
              </li>
              <li class="flex items-start gap-2.5 text-sm text-on-primary/60">
                <span class="mt-0.5 w-4 h-4 rounded-full bg-primary/10 text-primary flex items-center justify-center flex-shrink-0">
                  <svg class="w-2.5 h-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                </span>
                Scan QR Code à l'entrée
              </li>
            </ul>
            <div class="mt-6 pt-4 border-t border-gray-100">
              <span class="text-[11px] font-black uppercase tracking-widest text-primary">Fonction phare</span>
            </div>
          </div>
        </div>

        <!-- Card 2 -->
        <div
          class="relative bg-white rounded-2xl border border-gray-100 hover:border-primary transition-all duration-300 overflow-hidden opacity-0"
        >
          <div class="p-6 sm:p-7">
            <div
              class="w-10 h-10 rounded-xl bg-on-primary text-white flex items-center justify-center mb-4 shadow-lg"
              v-html="features[1].icon"
            ></div>
            <h3 class="text-lg font-extrabold text-on-primary mb-2 tracking-tight italic">
              {{ features[1].title }}
            </h3>
            <p class="text-on-primary/50 text-sm font-medium leading-relaxed">
              {{ features[1].desc }}
            </p>
          </div>
        </div>

        <!-- Card 3 -->
        <div
          class="relative bg-white rounded-2xl border border-gray-100 hover:border-primary transition-all duration-300 overflow-hidden opacity-0"
        >
          <div class="p-6 sm:p-7">
            <div
              class="w-10 h-10 rounded-xl bg-on-primary text-white flex items-center justify-center mb-4 shadow-lg"
              v-html="features[2].icon"
            ></div>
            <h3 class="text-lg font-extrabold text-on-primary mb-2 tracking-tight italic">
              {{ features[2].title }}
            </h3>
            <p class="text-on-primary/50 text-sm font-medium leading-relaxed">
              {{ features[2].desc }}
            </p>
          </div>
        </div>

        <!-- Card 4 - Dashboard Pro -->
        <div
          class="relative bg-white rounded-2xl border border-gray-100 hover:border-primary transition-all duration-300 overflow-hidden opacity-0"
        >
          <div class="p-6 sm:p-7">
            <div
              class="w-10 h-10 rounded-xl bg-on-primary text-white flex items-center justify-center mb-4 shadow-lg"
              v-html="features[3].icon"
            ></div>
            <h3 class="text-lg font-extrabold text-on-primary mb-2 tracking-tight italic">
              {{ features[3].title }}
            </h3>
            <p class="text-on-primary/50 text-sm font-medium leading-relaxed mb-4">
              {{ features[3].desc }}
            </p>
            <ul class="space-y-1.5 mt-2">
              <li class="flex items-center gap-2 text-xs text-on-primary/50 font-medium">
                <span class="w-1.5 h-1.5 rounded-full bg-primary"></span>
                Statistiques en temps réel
              </li>
              <li class="flex items-center gap-2 text-xs text-on-primary/50 font-medium">
                <span class="w-1.5 h-1.5 rounded-full bg-primary"></span>
                Export CSV des données
              </li>
              <li class="flex items-center gap-2 text-xs text-on-primary/50 font-medium">
                <span class="w-1.5 h-1.5 rounded-full bg-primary"></span>
                Gestion des accès et rôles
              </li>
            </ul>
          </div>
        </div>

        <!-- Card 5 - Phone Mockup -->
        <div class="flex items-center justify-center opacity-0">
          <img
            src="@/assets/images/event.png"
            alt="Application mobile"
            class="max-w-[200px] w-full rounded-2xl object-cover"
          />
        </div>

        <!-- Card 6 - Support Dédié -->
        <div
          class="relative bg-gradient-to-br from-primary to-primary/80 text-white rounded-2xl hover:shadow-xl transition-all duration-300 overflow-hidden opacity-0"
        >
          <div class="p-6 sm:p-8 flex flex-col items-start h-full">
            <div class="text-3xl font-black italic leading-none mb-3">&#10003;</div>
            <h3 class="text-lg font-extrabold mb-2 tracking-tight italic">
              {{ features[4].title }}
            </h3>
            <p class="text-white/80 text-sm font-medium leading-relaxed">
              {{ features[4].desc }} Un conseiller dédié vous est attribué dès votre inscription pour vous accompagner à chaque étape, de la configuration de votre événement jusqu'au bilan final.
            </p>
            <div class="mt-4 flex-1 flex flex-col justify-end w-full">
              <div class="flex items-center gap-3 p-3 rounded-xl bg-white/10 backdrop-blur-sm border border-white/10">
                <div class="w-8 h-8 rounded-full bg-white/20 flex items-center justify-center flex-shrink-0">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>
                </div>
                <div>
                  <p class="text-[10px] font-black uppercase tracking-widest text-white/60">Temps de réponse</p>
                  <p class="text-sm font-bold">&lt; 30 minutes</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="absolute bottom-0 left-0 w-96 h-96 bg-secondary/5 rounded-full blur-[120px] -translate-x-1/3 pointer-events-none"></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const sectionRef = ref(null)
const badgeRef = ref(null)
const headerRef = ref(null)
const gridRef = ref(null)

const features = [
  {
    title: 'Billetterie Élite',
    desc: 'Une infrastructure robuste pour gérer des milliers de réservations simultanées en toute sécurité.',
    icon: `<svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"/></svg>`,
  },
  {
    title: 'Votes Certifiés',
    desc: "Garantissez l'intégrité de vos concours avec notre technologie de vérification en temps réel.",
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"/></svg>`,
  },
  {
    title: 'Sécurité Totale',
    desc: 'Chaque ticket est protégé par un cryptage unique et un QR Code infalsifiable.',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z"/></svg>`,
  },
  {
    title: 'Dashboard Pro',
    desc: 'Pilotez votre événement avec des données précises et des outils de gestion simplifiés.',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"/></svg>`,
  },
  {
    title: 'Support Dédié',
    desc: 'Nos experts vous accompagnent 24h/7j pour garantir le succès de vos projets.',
    icon: `<svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"/></svg>`,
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
    { threshold: 0.1 }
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

  const header = headerRef.value
  if (header) {
    setTimeout(() => {
      header.animate(
        [
          { transform: 'translateY(-15px)', opacity: 0 },
          { transform: 'translateY(0)', opacity: 1 },
        ],
        { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
      )
    }, 400)
  }

  const grid = gridRef.value
  if (grid) {
    setTimeout(() => {
      const cards = grid.children
      for (let i = 0; i < cards.length; i++) {
        const card = cards[i]
        const delay = 200 + i * 100
        setTimeout(() => {
          card.animate(
            [
              { transform: 'translateY(40px)', opacity: 0 },
              { transform: 'translateY(0)', opacity: 1 },
            ],
            { duration: 500, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', fill: 'forwards' }
          )
        }, delay)
      }
    }, 800)
  }
}
</script>
