<template>
  <div class="min-h-screen bg-gray-50 pt-20 lg:pt-24">
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <!-- Header -->
      <div class="mb-8">
        <h1 class="text-2xl font-extrabold text-gray-900">Tableau de bord</h1>
        <p class="text-sm text-gray-500 mt-1">Bienvenue, {{ authStore.user?.firstName }} {{ authStore.user?.lastName }}</p>
      </div>

      <!-- Status Banner for inactive accounts -->
      <div v-if="!authStore.user?.actif" class="mb-6 bg-amber-50 border border-amber-200 rounded-xl p-4">
        <div class="flex items-center gap-3">
          <svg class="w-5 h-5 text-amber-500 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L4.082 16.5c-.77.833.192 2.5 1.732 2.5z"/>
          </svg>
          <div>
            <p class="text-sm font-bold text-amber-800">Compte en attente de validation</p>
            <p class="text-xs text-amber-600 mt-0.5">Votre compte organisateur est en cours de validation par l'administrateur. Vous recevrez un email une fois approuvé.</p>
          </div>
        </div>
      </div>

      <!-- Stats -->
      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4 mb-8">
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm">
          <p class="text-xs font-bold text-gray-400 uppercase tracking-wider">Mes événements</p>
          <p class="text-3xl font-extrabold text-gray-900 mt-2">{{ stats.events }}</p>
        </div>
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm">
          <p class="text-xs font-bold text-gray-400 uppercase tracking-wider">Tickets vendus</p>
          <p class="text-3xl font-extrabold text-gray-900 mt-2">{{ stats.tickets }}</p>
        </div>
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm">
          <p class="text-xs font-bold text-gray-400 uppercase tracking-wider">Revenus</p>
          <p class="text-3xl font-extrabold text-primary mt-2">{{ stats.revenue }}</p>
        </div>
      </div>

      <!-- Quick Actions -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm p-6">
        <h2 class="text-lg font-bold text-gray-900 mb-4">Actions rapides</h2>
        <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
          <router-link
            to="/events"
            class="flex items-center gap-4 p-4 rounded-xl border border-gray-100 hover:border-primary/30 hover:bg-primary/5 transition-all group"
          >
            <div class="w-10 h-10 bg-primary/10 rounded-xl flex items-center justify-center group-hover:bg-primary/20 transition-colors">
              <svg class="w-5 h-5 text-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/>
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/>
              </svg>
            </div>
            <div>
              <p class="text-sm font-bold text-gray-900">Voir les événements</p>
              <p class="text-xs text-gray-500">Parcourir le catalogue</p>
            </div>
          </router-link>

          <div class="flex items-center gap-4 p-4 rounded-xl border border-gray-100 opacity-50 cursor-not-allowed">
            <div class="w-10 h-10 bg-gray-100 rounded-xl flex items-center justify-center">
              <svg class="w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
              </svg>
            </div>
            <div>
              <p class="text-sm font-bold text-gray-900">Créer un événement</p>
              <p class="text-xs text-gray-500">Bientôt disponible</p>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()

const stats = reactive({
  events: 0,
  tickets: 0,
  revenue: '0 USD',
})
</script>
