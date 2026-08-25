<template>
  <div class="min-h-screen flex items-center justify-center bg-gray-50 font-sans">
    <div class="max-w-md w-full text-center p-8">
      <div v-if="loading" class="space-y-4">
        <div class="animate-spin h-10 w-10 border-4 border-primary border-t-transparent rounded-full mx-auto"></div>
        <p class="text-sm text-gray-500">Activation de votre compte...</p>
      </div>

      <div v-else-if="success" class="space-y-4">
        <div class="w-16 h-16 bg-green-100 rounded-full flex items-center justify-center mx-auto">
          <svg class="w-8 h-8 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"/>
          </svg>
        </div>
        <h1 class="text-xl font-extrabold text-gray-900">Compte activé !</h1>
        <p class="text-sm text-gray-500">Votre compte organisateur a été activé. Vous pouvez maintenant vous connecter.</p>
        <router-link
          to="/login"
          class="inline-block bg-on-primary text-white font-bold py-3 px-8 rounded-xl text-sm hover:shadow-lg transition-all"
        >
          SE CONNECTER
        </router-link>
      </div>

      <div v-else class="space-y-4">
        <div class="w-16 h-16 bg-red-100 rounded-full flex items-center justify-center mx-auto">
          <svg class="w-8 h-8 text-red-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
          </svg>
        </div>
        <h1 class="text-xl font-extrabold text-gray-900">Erreur d'activation</h1>
        <p class="text-sm text-gray-500">{{ error }}</p>
        <router-link
          to="/login"
          class="inline-block bg-on-primary text-white font-bold py-3 px-8 rounded-xl text-sm hover:shadow-lg transition-all"
        >
          RETOUR AU LOGIN
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { apiClient } from '@/services/api'

const route = useRoute()
const loading = ref(true)
const success = ref(false)
const error = ref('')

onMounted(async () => {
  const trackingId = route.params.trackingId as string
  try {
    await apiClient.patch(`/user/etat/${trackingId}`, null, { params: { etat: true } })
    success.value = true
  } catch (err: any) {
    error.value = err.response?.data?.message || "Impossible d'activer votre compte."
  } finally {
    loading.value = false
  }
})
</script>
