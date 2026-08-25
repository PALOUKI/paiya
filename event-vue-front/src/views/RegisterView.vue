<template>
  <div class="h-screen flex overflow-hidden font-sans relative bg-white">
    <!-- Left Side: Pro Visual (Light Mode) -->
    <div
      class="hidden lg:flex lg:w-1/2 relative items-center justify-center overflow-hidden bg-[#FAFAFB]"
    >
      <!-- Permanent Brand Gradient (Ascending from bottom - Light Version) -->
      <div
        class="absolute inset-0 opacity-20 bg-gradient-to-t from-[#f29200] via-transparent to-transparent"
      ></div>

      <!-- Bottom Glow (Subtle Light Version) -->
      <div
        class="absolute bottom-[-20%] left-[-10%] w-[80%] h-[60%] bg-primary/5 rounded-full blur-[100px]"
      ></div>

      <!-- Content Container -->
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
          <transition name="slide-up" mode="out-in">
            <div :key="selectedRole + currentStep">
              <div
                class="inline-flex items-center gap-2 px-3 py-1 rounded-full bg-primary/5 text-primary text-[9px] font-black uppercase tracking-[0.3em] mb-6 border border-primary/10"
              >
                <span class="w-1.5 h-1.5 rounded-full bg-primary"></span>
                ÉTAPE 0{{ currentStep }} / 02
              </div>
              <h1
                class="text-3xl md:text-4xl lg:text-5xl font-extrabold text-on-primary leading-[1] mb-6 tracking-tighter italic uppercase"
              >
                {{
                  currentStep === 1
                    ? selectedRole === 'USER'
                      ? 'REJOIGNEZ'
                      : 'CRÉEZ'
                    : 'SÉCURISEZ'
                }}
                <br />
                <span class="text-primary italic">
                  {{ currentStep === 1 ? "L'AVENTURE." : 'VOTRE ACCÈS.' }}
                </span>
              </h1>
              <p class="text-base text-on-primary/50 leading-relaxed max-w-xs font-medium">
                {{
                  currentStep === 1
                    ? 'Commencez par nous dire qui vous êtes pour personnaliser votre expérience.'
                    : 'Dernière étape ! Configurez vos identifiants pour accéder à la plateforme.'
                }}
              </p>
            </div>
          </transition>
        </div>

        <div class="mt-auto flex items-center gap-8">
          <div v-for="(stat, idx) in stats" :key="idx">
            <div class="text-xl font-black text-on-primary">{{ stat.val }}</div>
            <div class="text-[9px] font-bold text-on-primary/30 uppercase tracking-[0.2em]">
              {{ stat.label }}
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Right Side: 2-Step Form -->
    <div
      class="w-full lg:w-1/2 flex items-center justify-center p-6 md:p-10 relative bg-white overflow-hidden"
    >
      <div
        class="max-w-md w-full relative z-10 glass-card p-6 sm:p-8 md:p-10 shadow-[0_16px_32px_-8px_rgba(0,0,0,0.06)] rounded-[1.5rem] sm:rounded-[2rem] border border-gray-100 bg-white/50"
      >
        <div class="mb-8">
          <div class="flex justify-between items-center mb-4">
            <h2 class="text-2xl font-extrabold text-on-primary tracking-tighter italic">
              S'inscrire.
            </h2>
            <div class="flex gap-1">
              <div
                :class="[
                  'w-6 h-1 rounded-full transition-all duration-500',
                  currentStep === 1 ? 'bg-primary' : 'bg-gray-200',
                ]"
              ></div>
              <div
                :class="[
                  'w-6 h-1 rounded-full transition-all duration-500',
                  currentStep === 2 ? 'bg-primary' : 'bg-gray-200',
                ]"
              ></div>
            </div>
          </div>

          <!-- Step 1: Identity & Role -->
          <transition name="fade-slide-step" mode="out-in">
            <div v-if="currentStep === 1" key="step1" class="space-y-6">
              <!-- Role Selection -->
              <div class="space-y-2">
                <label
                  class="block text-[9px] font-black uppercase tracking-widest text-on-primary/30"
                  >Je suis un...</label
                >
                <div class="flex p-1 bg-gray-100/50 rounded-xl border border-gray-100">
                  <button
                    type="button"
                    @click="selectedRole = 'USER'"
                    :class="[
                      'flex-1 py-2 text-[9px] font-black rounded-lg transition-all duration-500 tracking-widest',
                      selectedRole === 'USER'
                        ? 'bg-on-primary text-white scale-[1.05]'
                        : 'text-on-primary/30',
                    ]"
                  >
                    UTILISATEUR
                  </button>
                  <button
                    type="button"
                    @click="selectedRole = 'ADMIN_EVENT'"
                    :class="[
                      'flex-1 py-2 text-[9px] font-black rounded-lg transition-all duration-500 tracking-widest',
                      selectedRole === 'ADMIN_EVENT'
                        ? 'bg-on-primary text-white scale-[1.05]'
                        : 'text-on-primary/30',
                    ]"
                  >
                    ORGANISATEUR
                  </button>
                </div>
              </div>

              <!-- Name Fields -->
              <div class="grid grid-cols-2 gap-4">
              <div class="relative group">
                <input
                  v-model="firstName"
                  type="text"
                  required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                  placeholder="Prénom"
                />
                <label
                  class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest"
                  >PRÉNOM</label
                >
              </div>
              <div class="relative group">
                <input
                  v-model="lastName"
                  type="text"
                  required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                  placeholder="Nom"
                />
                <label
                  class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest"
                  >NOM</label
                >
              </div>
              </div>

              <!-- Phone & Country -->
              <div class="space-y-6">
              <div class="relative group">
                <input
                  v-model="country"
                  list="countries"
                  type="text"
                  required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                  placeholder="Pays"
                />
                <label
                  class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest"
                  >PAYS D'ORIGINE</label
                >
                <datalist id="countries">
                  <option v-for="c in countryList" :key="c" :value="c"></option>
                </datalist>
              </div>
              <div class="relative group">
                <input
                  v-model="phone"
                  type="tel"
                  required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                  placeholder="Tél"
                />
                <label
                  class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest"
                  >TÉLÉPHONE</label
                >
              </div>
              </div>

              <button
                @click="goToStep2"
                type="button"
                class="w-full bg-on-primary text-white font-black py-4 rounded-xl transition-all duration-500 hover:shadow-xl flex items-center justify-center gap-3 group text-sm"
              >
                CONTINUER
                <div
                  class="w-6 h-[2px] bg-primary group-hover:w-10 transition-all duration-500"
                ></div>
              </button>
            </div>

            <!-- Step 2: Account & Security -->
            <div v-else key="step2" class="space-y-6">
              <div
                v-if="authStore.error"
                class="bg-red-50 border border-red-200 text-red-700 px-4 py-2.5 rounded-xl text-[10px] font-bold uppercase tracking-wider"
              >
                {{ authStore.error }}
              </div>
              <div class="space-y-6">
              <div class="relative group">
                <input
                  v-model="email"
                  type="email"
                  required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                  placeholder="Email"
                />
                <label
                  class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest"
                  >ADRESSE EMAIL</label
                >
              </div>
              <div class="relative group">
                <input
                  v-model="password"
                  :type="showPassword ? 'text' : 'password'"
                  required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-3 pr-14 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold text-sm"
                  placeholder="Pass"
                />
                <label
                  class="absolute left-0 top-3 text-on-primary/30 text-xs font-bold pointer-events-none transition-all duration-300 peer-focus:-top-3 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-3 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest"
                  >MOT DE PASSE</label
                >
                <button
                  type="button"
                  @click="showPassword = !showPassword"
                  class="absolute right-0 top-3 text-[10px] font-black text-primary hover:opacity-70 transition-opacity tracking-tighter uppercase"
                >
                  {{ showPassword ? 'MASQUER' : 'VOIR' }}
                </button>
              </div>
              </div>

              <div class="flex items-center gap-3 py-1">
                <input
                  v-model="acceptTerms"
                  type="checkbox"
                  id="terms"
                  class="w-5 h-5 rounded border-2 border-gray-100 text-on-primary focus:ring-0 accent-on-primary cursor-pointer"
                />
                <label
                  for="terms"
                  class="text-[9px] text-on-primary/30 font-bold uppercase tracking-wider leading-tight"
                  >J'accepte les
                  <router-link to="/terms" class="text-on-primary border-b border-primary"
                    >conditions générales</router-link
                  >
                  d'utilisation.</label
                >
              </div>

              <div class="flex flex-col gap-3">
                <button
                  @click="handleRegister"
                  type="submit"
                  :disabled="authStore.loading"
                  class="w-full bg-on-primary text-white font-black py-4 rounded-xl transition-all duration-500 hover:shadow-xl flex items-center justify-center gap-3 group disabled:opacity-50 disabled:cursor-not-allowed text-sm"
                >
                  <svg v-if="authStore.loading" class="animate-spin h-4 w-4" viewBox="0 0 24 24">
                    <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" fill="none" />
                    <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" />
                  </svg>
                  <span v-if="!authStore.loading">CRÉER MON COMPTE</span>
                  <span v-else>INSCRIPTION...</span>
                  <div
                    class="w-6 h-[2px] bg-primary group-hover:w-10 transition-all duration-500"
                  ></div>
                </button>
                <button
                  @click="currentStep = 1"
                  class="text-[9px] font-black text-on-primary/30 hover:text-on-primary transition-colors uppercase tracking-[0.2em]"
                >
                  Retour à l'étape précédente
                </button>
              </div>
            </div>
          </transition>

          <p
            class="text-center text-[9px] font-bold text-on-primary/30 tracking-widest uppercase mt-6"
          >
            Déjà inscrit ?
            <router-link to="/login" class="text-on-primary border-b-2 border-primary ml-2"
              >Connexion</router-link
            >
          </p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()

const currentStep = ref(1)
const selectedRole = ref('USER')
const firstName = ref('')
const lastName = ref('')
const phone = ref('')
const country = ref('')
const email = ref('')
const password = ref('')
const showPassword = ref(false)
const acceptTerms = ref(false)

const stats = [
  { val: '24/7', label: 'Support' },
  { val: '100%', label: 'Sécurisé' },
  { val: 'No.1', label: 'Event' },
]

const countryList = [
  'Togo',
  'Bénin',
  "Côte d'Ivoire",
  'Ghana',
  'France',
  'Canada',
  'Sénégal',
  'Mali',
  'Burkina Faso',
  'Gabon',
]

const goToStep2 = () => {
  if (!firstName.value || !lastName.value || !phone.value || !country.value) {
    return
  }
  currentStep.value = 2
}

const handleRegister = async () => {
  if (!acceptTerms.value) {
    return
  }
  await authStore.register({
    firstName: firstName.value,
    lastName: lastName.value,
    phone: phone.value,
    email: email.value,
    password: password.value,
    role: selectedRole.value,
    country: country.value,
  })
}
</script>

<style scoped>
.slide-up-enter-active,
.slide-up-leave-active {
  transition: all 0.6s cubic-bezier(0.16, 1, 0.3, 1);
}
.slide-up-enter-from {
  opacity: 0;
  transform: translateY(40px);
}
.slide-up-leave-to {
  opacity: 0;
  transform: translateY(-40px);
}

.fade-slide-step-enter-active,
.fade-slide-step-leave-active {
  transition: all 0.5s ease;
}
.fade-slide-step-enter-from {
  opacity: 0;
  transform: translateX(20px);
}
.fade-slide-step-leave-to {
  opacity: 0;
  transform: translateX(-20px);
}
</style>
