<template>
  <div class="bg-bg min-h-screen font-sans antialiased text-on-primary pt-24 lg:pt-32 pb-20">
    <div class="max-w-4xl mx-auto px-8 lg:px-12">
      <!-- Header -->
      <div class="mb-12">
        <p class="text-[10px] font-bold uppercase tracking-[0.32em] text-on-primary/30">
          Mon Compte
        </p>
        <h1 class="text-3xl md:text-4xl font-extrabold text-on-primary mt-2 italic">
          Mon <span class="text-primary underline decoration-primary/20 underline-offset-8">Profil</span>
        </h1>
      </div>

      <div class="grid gap-10 lg:grid-cols-2">
        <!-- Section: Update Profile -->
        <div class="bg-white rounded-[2.5rem] border border-gray-100 p-8 md:p-10 shadow-sm">
          <div class="flex items-center gap-3 mb-8">
            <div class="w-10 h-10 rounded-xl bg-primary/10 flex items-center justify-center text-primary">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                <path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" />
                <circle cx="9" cy="7" r="4" />
                <path d="M22 21v-2a4 4 0 0 0-3-3.87M16 3.13a4 4 0 0 1 0 7.75" />
              </svg>
            </div>
            <h2 class="text-2xl font-extrabold text-on-primary tracking-tight italic">
              Informations <span class="text-primary">Personnelles</span>
            </h2>
          </div>

          <div v-if="profileSuccess" class="bg-green-50 border border-green-200 text-green-700 px-5 py-3 rounded-2xl text-xs font-bold uppercase tracking-wider mb-6">
            {{ profileSuccess }}
          </div>

          <form @submit.prevent="handleUpdateProfile" class="space-y-6">
            <div class="grid grid-cols-2 gap-4">
              <div class="relative group">
                <input v-model="profileForm.firstName" type="text" required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-4 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold"
                  placeholder="Prénom" />
                <label class="absolute left-0 top-4 text-on-primary/30 font-bold pointer-events-none transition-all duration-300 peer-focus:-top-4 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-4 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest">PRÉNOM</label>
              </div>
              <div class="relative group">
                <input v-model="profileForm.lastName" type="text" required
                  class="peer w-full bg-transparent border-b-2 border-gray-100 py-4 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold"
                  placeholder="Nom" />
                <label class="absolute left-0 top-4 text-on-primary/30 font-bold pointer-events-none transition-all duration-300 peer-focus:-top-4 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-4 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest">NOM</label>
              </div>
            </div>

            <div class="relative group">
              <input v-model="profileForm.phone" type="tel" required
                class="peer w-full bg-transparent border-b-2 border-gray-100 py-4 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold"
                placeholder="Téléphone" />
              <label class="absolute left-0 top-4 text-on-primary/30 font-bold pointer-events-none transition-all duration-300 peer-focus:-top-4 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-4 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest">TÉLÉPHONE</label>
            </div>

            <div class="relative group">
              <input v-model="profileForm.country" type="text" required
                class="peer w-full bg-transparent border-b-2 border-gray-100 py-4 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold"
                placeholder="Pays" />
              <label class="absolute left-0 top-4 text-on-primary/30 font-bold pointer-events-none transition-all duration-300 peer-focus:-top-4 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-4 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest">PAYS</label>
            </div>

            <div class="relative group">
              <input :value="authStore.user?.email" type="email" disabled
                class="peer w-full bg-gray-50 border-b-2 border-gray-100 py-4 outline-none text-on-primary/50 font-bold cursor-not-allowed"
                placeholder="Email" />
              <label class="absolute left-0 top-4 text-on-primary/20 font-bold pointer-events-none text-[10px] uppercase tracking-widest">EMAIL</label>
            </div>

            <button type="submit" :disabled="profileLoading"
              class="group relative w-full px-8 py-4 text-[11px] font-bold uppercase tracking-widest border-2 border-on-primary text-on-primary rounded-full overflow-hidden transition-all duration-300 disabled:opacity-40 disabled:cursor-not-allowed">
              <span class="relative z-10 group-hover:text-white transition-colors duration-300">
                {{ profileLoading ? 'ENREGISTREMENT...' : 'ENREGISTRER' }}
              </span>
              <div class="absolute inset-0 bg-on-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"></div>
            </button>
          </form>
        </div>

        <!-- Section: Change Password -->
        <div class="bg-white rounded-[2.5rem] border border-gray-100 p-8 md:p-10 shadow-sm">
          <div class="flex items-center gap-3 mb-8">
            <div class="w-10 h-10 rounded-xl bg-primary/10 flex items-center justify-center text-primary">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                <rect x="3" y="11" width="18" height="11" rx="2" ry="2" />
                <path d="M7 11V7a5 5 0 0 1 10 0v4" />
              </svg>
            </div>
            <h2 class="text-2xl font-extrabold text-on-primary tracking-tight italic">
              Mot de <span class="text-primary">Passe</span>
            </h2>
          </div>

          <div v-if="passwordSuccess" class="bg-green-50 border border-green-200 text-green-700 px-5 py-3 rounded-2xl text-xs font-bold uppercase tracking-wider mb-6">
            {{ passwordSuccess }}
          </div>
          <div v-if="passwordError" class="bg-red-50 border border-red-200 text-red-700 px-5 py-3 rounded-2xl text-xs font-bold uppercase tracking-wider mb-6">
            {{ passwordError }}
          </div>

          <form @submit.prevent="handleUpdatePassword" class="space-y-6">
            <div class="relative group">
              <input v-model="passwordForm.oldPassword" type="password" required
                class="peer w-full bg-transparent border-b-2 border-gray-100 py-4 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold"
                placeholder="Ancien" />
              <label class="absolute left-0 top-4 text-on-primary/30 font-bold pointer-events-none transition-all duration-300 peer-focus:-top-4 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-4 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest">ANCIEN MOT DE PASSE</label>
            </div>
            <div class="relative group">
              <input v-model="passwordForm.newPassword" type="password" required
                class="peer w-full bg-transparent border-b-2 border-gray-100 py-4 outline-none focus:border-primary transition-all duration-500 placeholder-transparent text-on-primary font-bold"
                placeholder="Nouveau" />
              <label class="absolute left-0 top-4 text-on-primary/30 font-bold pointer-events-none transition-all duration-300 peer-focus:-top-4 peer-focus:text-[10px] peer-focus:text-primary peer-[:not(:placeholder-shown)]:-top-4 peer-[:not(:placeholder-shown)]:text-[10px] uppercase tracking-widest">NOUVEAU MOT DE PASSE</label>
            </div>

            <button type="submit" :disabled="passwordLoading"
              class="group relative w-full px-8 py-4 text-[11px] font-bold uppercase tracking-widest border-2 border-on-primary text-on-primary rounded-full overflow-hidden transition-all duration-300 disabled:opacity-40 disabled:cursor-not-allowed">
              <span class="relative z-10 group-hover:text-white transition-colors duration-300">
                {{ passwordLoading ? 'MISE À JOUR...' : 'METTRE À JOUR' }}
              </span>
              <div class="absolute inset-0 bg-on-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"></div>
            </button>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useAuthStore } from '@/stores/auth'
import { authService } from '@/services/auth.service'

const authStore = useAuthStore()

const profileForm = ref({
  firstName: '',
  lastName: '',
  phone: '',
  country: '',
})
const profileLoading = ref(false)
const profileSuccess = ref<string | null>(null)

const passwordForm = ref({
  oldPassword: '',
  newPassword: '',
})
const passwordLoading = ref(false)
const passwordSuccess = ref<string | null>(null)
const passwordError = ref<string | null>(null)

const handleUpdateProfile = async () => {
  if (!authStore.user) return
  profileLoading.value = true
  profileSuccess.value = null
  try {
    await authService.updateUserProfile(
      {
        firstName: profileForm.value.firstName,
        lastName: profileForm.value.lastName,
        phone: profileForm.value.phone,
        country: profileForm.value.country,
      },
      authStore.user.trackingId,
    )
    authStore.user.firstName = profileForm.value.firstName
    authStore.user.lastName = profileForm.value.lastName
    authStore.user.phone = profileForm.value.phone
    authStore.user.country = profileForm.value.country
    localStorage.setItem('user', JSON.stringify(authStore.user))
    profileSuccess.value = 'Profil mis à jour avec succès'
    setTimeout(() => { profileSuccess.value = null }, 4000)
  } catch {
    profileSuccess.value = 'Erreur lors de la mise à jour du profil'
  } finally {
    profileLoading.value = false
  }
}

const handleUpdatePassword = async () => {
  if (!authStore.user) return
  passwordLoading.value = true
  passwordSuccess.value = null
  passwordError.value = null
  try {
    await authService.updateUserPassword(
      {
        oldPassword: passwordForm.value.oldPassword,
        newPassword: passwordForm.value.newPassword,
      },
      authStore.user.trackingId,
    )
    passwordForm.value.oldPassword = ''
    passwordForm.value.newPassword = ''
    passwordSuccess.value = 'Mot de passe mis à jour avec succès'
    setTimeout(() => { passwordSuccess.value = null }, 4000)
  } catch (err: any) {
    passwordError.value = err.response?.data?.message || 'Erreur lors du changement de mot de passe'
  } finally {
    passwordLoading.value = false
  }
}

onMounted(() => {
  if (authStore.user) {
    profileForm.value.firstName = authStore.user.firstName
    profileForm.value.lastName = authStore.user.lastName
    profileForm.value.phone = authStore.user.phone
    profileForm.value.country = authStore.user.country
  }
})
</script>
