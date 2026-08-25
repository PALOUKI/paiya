<template>
  <footer id="contact" class="relative bg-white pt-20 pb-8 overflow-hidden font-sans border-t border-gray-100">
    <!-- Artistic Oblique Traverse -->
    <div class="absolute inset-0 pointer-events-none overflow-hidden opacity-[0.03]">
      <div
        class="absolute top-[-50%] left-[-10%] w-[150%] h-[200%] bg-on-primary rotate-[-15deg] origin-top-left"
      ></div>
    </div>

    <!-- Subtle Background Art -->
    <div class="absolute inset-0 pointer-events-none opacity-40">
      <div class="absolute bottom-0 left-0 w-96 h-96 bg-primary/5 rounded-full blur-[120px]"></div>
      <div class="absolute top-0 right-0 w-96 h-96 bg-secondary/5 rounded-full blur-[100px]"></div>
    </div>

    <div class="relative mx-auto max-w-[115rem] px-8 lg:px-16">
      <div class="grid gap-12 lg:grid-cols-4 mb-12">
        <!-- Brand Section -->
        <div class="lg:col-span-1">
          <router-link to="/" class="mb-6 inline-block group">
            <img
              src="@/assets/images/logo.svg"
              class="h-7 w-auto group-hover:scale-105 transition-transform duration-500"
              style="
                filter: invert(62%) sepia(83%) saturate(3025%) hue-rotate(10deg) brightness(103%)
                  contrast(101%);
              "
              alt="Logo"
            />
          </router-link>

          <p
            class="mb-6 max-w-sm text-lg text-on-primary/60 font-medium leading-relaxed italic font-serif"
          >
            "Créer l'infrastructure technologique des émotions partagées."
          </p>

          <div class="flex gap-3">
            <a
              v-for="social in socials"
              :key="social.label"
              :href="social.url"
              class="w-10 h-10 rounded-xl bg-gray-50 border border-gray-100 flex items-center justify-center text-on-primary/30 hover:bg-primary hover:text-white hover:border-primary transition-all duration-500"
              v-html="social.icon"
            >
            </a>
          </div>
        </div>

        <!-- Links Sections -->
        <div v-for="(group, index) in linkGroups" :key="index">
          <h3 class="mb-4 text-xs font-black uppercase tracking-[0.3em] text-on-primary/30">
            {{ group.title }}
          </h3>
          <ul class="space-y-3">
            <li v-for="link in group.links" :key="link.label">
              <router-link
                :to="link.to"
                class="text-base font-bold text-on-primary/70 hover:text-primary transition-colors tracking-tight"
                >{{ link.label }}</router-link
              >
            </li>
          </ul>
        </div>

        <!-- Contact/Premium Card -->
        <div class="lg:col-span-1">
          <div
            v-reveal="{ animation: 'scale' }"
            class="bg-gray-50 p-6 rounded-[1.5rem] border border-gray-100 relative group overflow-hidden shadow-sm hover:shadow-2xl hover:bg-white transition-all duration-500"
          >
            <!-- Glow effect on hover -->
            <div
              class="absolute inset-0 bg-primary/5 opacity-0 group-hover:opacity-100 transition-opacity duration-700"
            ></div>

            <h3
              class="relative z-10 text-2xl font-extrabold text-on-primary mb-4 leading-tight italic"
            >
              Prêt à <span class="text-primary">vibrer</span> ?
            </h3>
            <p class="relative z-10 text-on-primary/40 text-base mb-6 font-medium leading-relaxed">
              Rejoignez les organisateurs qui font bouger le pays.
            </p>

            <a
              href="https://wa.me/22893776222"
              target="_blank"
              rel="noopener noreferrer"
              class="relative z-10 w-full flex items-center justify-center gap-2 py-4 bg-primary text-white font-bold uppercase tracking-widest text-xs rounded-xl hover:shadow-2xl transition-all mb-3"
            >
              <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24"><path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.437 9.884-9.885 9.884m8.413-18.297A11.815 11.815 0 0012.05 0C5.495 0 .16 5.335.157 11.892c0 2.096.547 4.142 1.588 5.945L.057 24l6.305-1.654a11.882 11.882 0 005.683 1.448h.005c6.554 0 11.89-5.335 11.893-11.893a11.821 11.821 0 00-3.48-8.413z"/></svg>
              Nous écrire sur WhatsApp
            </a>
            <router-link
              to="/register"
              class="relative z-10 w-full flex items-center justify-center py-4 bg-on-primary text-white font-bold uppercase tracking-widest text-xs rounded-xl hover:shadow-2xl transition-all"
            >
              Organiser un Event
            </router-link>
          </div>
        </div>
      </div>

      <!-- Bottom Bar -->
      <div
        class="pt-8 border-t border-gray-100 flex flex-col md:flex-row justify-between items-center gap-6"
      >
        <div class="flex items-center gap-6">
          <p class="text-xs font-bold text-on-primary/20 uppercase tracking-widest">
            © {{ currentYear }} Titan Event
          </p>
          <div class="w-1 h-1 rounded-full bg-gray-200"></div>
          <p class="text-xs font-bold text-on-primary/20 uppercase tracking-widest italic">
            Crafted for excellence
          </p>
        </div>

        <div class="flex gap-8">
          <a
            href="#"
            class="text-xs font-bold text-on-primary/20 hover:text-on-primary uppercase tracking-widest transition-colors"
            >Confidentialité</a
          >
          <router-link
            to="/terms"
            class="text-xs font-bold text-on-primary/20 hover:text-on-primary uppercase tracking-widest transition-colors"
            >CGU</router-link
          >
        </div>
      </div>
    </div>

    <!-- Scroll Top -->
    <Transition name="fade">
      <button
        v-show="showBackToTop"
        @click="scrollToTop"
        class="fixed bottom-10 right-10 w-12 h-12 bg-on-primary text-white rounded-2xl shadow-2xl flex items-center justify-center hover:-translate-y-2 transition-all duration-500 z-[110]"
      >
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 15l7-7 7 7" />
        </svg>
      </button>
    </Transition>
  </footer>
</template>

<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'

const currentYear = computed(() => new Date().getFullYear())
const showBackToTop = ref(false)

const linkGroups = [
  {
    title: 'Navigation',
    links: [
      { label: 'Découvrir', to: '/' },
      { label: 'Organiser', to: '/register' },
      { label: 'A Propos', to: '/#a-propos' },
      { label: 'Contact', to: '/#contact' },
    ],
  },
  {
    title: 'Légal',
    links: [
      { label: 'Mentions Légales', to: '#' },
      { label: 'Confidentialité', to: '#' },
      { label: 'Conditions d\'Utilisation', to: '/terms' },
    ],
  },
]

const socials = [
  {
    label: 'Facebook',
    url: '#',
    icon: `<svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M22 12c0-5.523-4.477-10-10-10S2 6.477 2 12c0 4.991 3.657 9.128 8.438 9.878v-6.987h-2.54V12h2.54V9.797c0-2.506 1.492-3.89 3.777-3.89 1.094 0 2.238.195 2.238.195v2.46h-1.26c-1.243 0-1.63.771-1.63 1.562V12h2.773l-.443 2.89h-2.33v6.988C18.343 21.128 22 16.991 22 12z"/></svg>`,
  },
  {
    label: 'Twitter',
    url: '#',
    icon: `<svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M23.953 4.57a10 10 0 01-2.825.775 4.958 4.958 0 002.163-2.723c-.951.555-2.005.959-3.127 1.184a4.92 4.92 0 00-8.384 4.482C7.69 8.095 4.067 6.13 1.64 3.162a4.822 4.922 0 00-.666 2.475c0 1.71.87 3.213 2.188 4.096a4.904 4.904 0 01-2.228-.616v.06a4.923 4.923 0 003.946 4.84 4.996 4.996 0 01-2.212.085 4.936 4.936 0 004.604 3.417 9.867 9.867 0 01-6.102 2.105c-.39 0-.779-.023-1.17-.067a13.995 13.995 0 007.557 2.209c9.053 0 13.998-7.496 13.998-13.985 0-.21 0-.42-.015-.63A9.935 9.935 0 0024 4.59z"/></svg>`,
  },
  {
    label: 'Instagram',
    url: '#',
    icon: `<svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M12 2.163c3.204 0 3.584.012 4.85.07 3.252.148 4.771 1.691 4.919 4.919.058 1.265.069 1.645.069 4.849 0 3.205-.012 3.584-.069 4.849-.149 3.225-1.664 4.771-4.919 4.919-1.266.058-1.644.07-4.85.07-3.204 0-3.584-.012-4.849-.07-3.26-.149-4.771-1.699-4.919-4.92-.058-1.265-.07-1.644-.07-4.849 0-3.204.013-3.583.07-4.849.149-3.227 1.664-4.771 4.919-4.919 1.266-.057 1.645-.069 4.849-.069zm0-2.163c-3.259 0-3.667.014-4.947.072-4.358.2-6.78 2.618-6.98 6.78-.059 1.281-.073 1.689-.073 4.948 0 3.259.014 3.668.072 4.948.2 4.358 2.618 6.78 6.78 6.98 1.281.058 1.689.072 4.948.072 3.259 0 3.668-.014 4.948-.072 4.354-.2 6.782-2.618 6.979-6.78.059-1.28.073-1.689.073-4.948 0-3.259-.014-3.667-.072-4.947-.196-4.354-2.617-6.78-6.979-6.98-1.281-.059-1.69-.073-4.949-.073zm0 5.838c-3.403 0-5.838 2.435-5.838 5.838s2.435 5.838 5.838 5.838 5.838-2.435 5.838-5.838-2.435-5.838-5.838-5.838zm0 9.674c-2.09 0-3.836-1.746-3.836-3.836s1.746-3.836 3.836-3.836 3.836 1.746 3.836 3.836-1.746 3.836-3.836 3.836zm5.846-10.435c0 .752-.61 1.362-1.362 1.362s-1.362-.61-1.362-1.362.61-1.362 1.362-1.362 1.362.61 1.362 1.362z"/></svg>`,
  },
  {
    label: 'LinkedIn',
    url: 'https://www.linkedin.com/company/titan-by-nitchcorp/?viewAsMember=true',
    icon: `<svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M20.447 20.452h-3.554v-5.569c0-1.328-.027-3.037-1.852-3.037-1.853 0-2.136 1.445-2.136 2.939v5.667H9.351V9h3.414v1.561h.046c.477-.9 1.637-1.85 3.37-1.85 3.601 0 4.267 2.37 4.267 5.455v6.286zM5.337 7.433a2.062 2.062 0 01-2.063-2.065 2.064 2.064 0 112.063 2.065zm1.782 13.019H3.555V9h3.564v11.452zM22.225 0H1.771C.792 0 0 .774 0 1.729v20.542C0 23.227.792 24 1.771 24h20.451C23.2 24 24 23.227 24 22.271V1.729C24 .774 23.2 0 22.222 0h.003z"/></svg>`,
  },
]

const handleScroll = () => {
  showBackToTop.value = window.scrollY > 400
}

const scrollToTop = () => {
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

onMounted(() => window.addEventListener('scroll', handleScroll))
onUnmounted(() => window.removeEventListener('scroll', handleScroll))
</script>
