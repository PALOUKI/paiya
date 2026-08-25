<template>
  <div class="min-h-screen flex overflow-hidden font-sans relative bg-white">
    <!-- Left Side: Pro Visual Narration (Light Mode) -->
    <div
      class="hidden lg:flex lg:w-1/2 relative items-center justify-center overflow-hidden bg-[#FAFAFB]"
    >
      <!-- Pro Background Layer -->
      <div class="absolute inset-0">
        <div
          class="absolute top-[-10%] right-[-10%] w-[70%] h-[70%] bg-primary/5 rounded-full blur-[100px]"
        ></div>
        <div
          class="absolute bottom-[-10%] left-[-10%] w-[60%] h-[60%] bg-secondary/5 rounded-full blur-[100px]"
        ></div>
      </div>

      <!-- Artistic Brush Strokes (Light SVG) -->
      <div
        class="absolute inset-0 flex items-center justify-center pointer-events-none opacity-[0.05]"
      >
        <svg
          class="absolute w-[150%] h-[150%] rotate-[-15deg]"
          viewBox="0 0 1000 1000"
          preserveAspectRatio="none"
        >
          <path
            d="M0,500 C200,400 400,600 600,500 C800,400 1000,600 1000,500 L1000,1000 L0,1000 Z"
            fill="url(#light-brush)"
          />
          <defs>
            <linearGradient id="light-brush" x1="0%" y1="0%" x2="100%" y2="100%">
              <stop offset="0%" style="stop-color: #f29200; stop-opacity: 1" />
              <stop offset="100%" style="stop-color: #6366f1; stop-opacity: 1" />
            </linearGradient>
          </defs>
        </svg>
      </div>

      <!-- Main Content -->
      <div class="relative z-10 p-16 text-on-primary w-full h-full flex flex-col">
        <div class="mb-auto">
          <router-link to="/">
            <img
              src="@/assets/images/logo.svg"
              class="h-10 w-auto"
              style="
                filter: invert(62%) sepia(83%) saturate(3025%) hue-rotate(10deg) brightness(103%)
                  contrast(101%);
              "
              alt="Logo"
            />
          </router-link>
        </div>

        <div class="max-w-xl mt-16">
          <div
            class="inline-block px-3 py-1 rounded-full bg-primary/5 text-primary text-[9px] font-bold uppercase tracking-[0.3em] mb-6 border border-primary/10"
          >
            L'expérience Ultime
          </div>
          <h1
            class="text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary leading-[1.1] mb-6 tracking-tight italic uppercase"
          >
            FAITES <span class="text-primary">VIBRER</span> <br />
            VOS ÉVÉNEMENTS.
          </h1>
          <p class="text-base text-on-primary/50 leading-relaxed max-w-sm font-medium">
            L'endroit où la technologie rencontre la passion événementielle.
          </p>
        </div>

        <div class="mt-auto flex items-center gap-4">
          <div class="flex -space-x-3">
            <img
              v-for="i in 3"
              :key="i"
              :src="`https://api.dicebear.com/9.x/avataaars/svg?seed=${i + 10}`"
              class="w-10 h-10 rounded-full border-4 border-[#FAFAFB]"
            />
          </div>
          <p class="text-[9px] font-bold text-on-primary/30 uppercase tracking-widest">
            +2k personnes nous ont rejoint
          </p>
        </div>
      </div>
    </div>

    <!-- Right Side: Ultra-Modern Form -->
    <div class="w-full lg:w-1/2 flex items-center justify-center p-6 md:p-10 relative bg-white">
      <div
        class="max-w-md w-full relative z-10 glass-card p-6 sm:p-8 md:p-10 shadow-[0_16px_32px_-8px_rgba(0,0,0,0.06)] rounded-[1.5rem] sm:rounded-[2rem] border border-gray-100 bg-white/50"
      >
        <!-- Logo for Mobile -->
        <div class="lg:hidden flex justify-center mb-8">
          <img
            src="@/assets/images/logo.svg"
            class="h-8 w-auto"
            style="
              filter: invert(62%) sepia(83%) saturate(3025%) hue-rotate(10deg) brightness(103%)
                contrast(101%);
            "
            alt="Logo"
          />
        </div>

        <div class="mb-8">
          <h2 class="text-2xl font-extrabold text-on-primary mb-2 tracking-tight">Bonjour.</h2>
          <p class="text-sm text-on-primary/50 font-medium">
            Connectez-vous pour accéder à vos tickets et événements exclusifs.
          </p>
        </div>

        <form @submit.prevent="handleLogin" class="space-y-5">
          <!-- Error message -->
          <div
            v-if="authStore.error"
            class="bg-red-50 border border-red-200 text-red-700 px-4 py-2.5 rounded-xl text-[10px] font-bold uppercase tracking-wider"
          >
            {{ authStore.error }}
          </div>

          <!-- Input Group -->
          <div class="space-y-4">
            <div class="relative group">
              <input
                v-model="email"
                type="email"
                required
                class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                placeholder="Email"
              />
              <label
                class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px]"
              >
                ADRESSE EMAIL
              </label>
              <div
                class="absolute bottom-0 left-0 w-0 h-[2px] bg-primary group-focus-within:w-full transition-all duration-500"
              ></div>
            </div>

            <div class="relative group">
              <input
                v-model="password"
                :type="showPassword ? 'text' : 'password'"
                required
                class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 pr-14 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                placeholder="Password"
              />
              <label
                class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px]"
              >
                MOT DE PASSE
              </label>
              <div
                class="absolute bottom-0 left-0 w-0 h-[2px] bg-primary group-focus-within:w-full transition-all duration-500"
              ></div>
              <button
                type="button"
                @click="showPassword = !showPassword"
                class="absolute right-0 top-3 text-[10px] font-black text-primary hover:opacity-70 transition-opacity tracking-tighter uppercase"
              >
                {{ showPassword ? 'MASQUER' : 'VOIR' }}
              </button>
            </div>
          </div>

          <!-- CTA Section -->
          <div class="space-y-4">
            <button
              type="submit"
              :disabled="authStore.loading"
              class="w-full bg-on-primary text-white font-bold py-4 rounded-xl transition-all duration-300 hover:shadow-xl hover:scale-[1.02] active:scale-[0.98] flex items-center justify-center gap-3 disabled:opacity-50 disabled:cursor-not-allowed text-sm"
            >
              <svg v-if="authStore.loading" class="animate-spin h-4 w-4" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" fill="none" />
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" />
              </svg>
              <span v-if="!authStore.loading">SE CONNECTER</span>
              <span v-else>CONNEXION...</span>
              <div class="w-6 h-[2px] bg-primary"></div>
            </button>

            <div class="flex items-center gap-3 py-1">
              <div class="h-px flex-1 bg-gray-100"></div>
              <span class="text-[9px] font-black text-on-primary/20 tracking-[0.2em] uppercase"
                >OU</span
              >
              <div class="h-px flex-1 bg-gray-100"></div>
            </div>

            <router-link
              to="/register"
              class="group relative w-full flex items-center justify-center py-4 rounded-xl border-2 border-primary text-primary font-bold overflow-hidden transition-all duration-300 active:scale-[0.98] text-sm"
            >
              <span class="relative z-10 group-hover:text-white transition-colors duration-300"
                >CRÉER UN COMPTE</span
              >
              <div
                class="absolute inset-0 bg-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"
              ></div>
            </router-link>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()

const email = ref('')
const password = ref('')
const showPassword = ref(false)

const handleLogin = async () => {
  await authStore.login({ email: email.value, password: password.value })
}
</script>

<style scoped>
@keyframes fade-in {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.animate-fade-in {
  animation: fade-in 1s cubic-bezier(0.16, 1, 0.3, 1) forwards;
}
</style>
