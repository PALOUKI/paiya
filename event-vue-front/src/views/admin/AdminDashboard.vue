<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Stats grid -->
      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm hover:shadow-md transition-shadow">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm font-medium text-gray-500">Utilisateurs</p>
              <p class="text-3xl font-black text-gray-900 mt-1">{{ adminStore.totalUsers }}</p>
            </div>
            <div class="w-12 h-12 bg-blue-50 rounded-xl flex items-center justify-center">
              <svg class="w-6 h-6 text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z"/>
              </svg>
            </div>
          </div>
          <p class="text-xs text-gray-400 mt-3">{{ adminStore.activeUsers }} actifs</p>
        </div>

        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm hover:shadow-md transition-shadow">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm font-medium text-gray-500">Organisateurs</p>
              <p class="text-3xl font-black text-gray-900 mt-1">{{ adminStore.totalOrganizers }}</p>
            </div>
            <div class="w-12 h-12 bg-purple-50 rounded-xl flex items-center justify-center">
              <svg class="w-6 h-6 text-purple-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 21V5a2 2 0 00-2-2H7a2 2 0 00-2 2v16m14 0h2m-2 0h-5m-9 0H3m2 0h5M9 7h1m-1 4h1m4-4h1m-1 4h1m-5 10v-5a1 1 0 011-1h2a1 1 0 011 1v5m-4 0h4"/>
              </svg>
            </div>
          </div>
          <p class="text-xs text-gray-400 mt-3">{{ adminStore.activeOrganizers }} actifs</p>
        </div>

        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm hover:shadow-md transition-shadow">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm font-medium text-gray-500">En attente</p>
              <p class="text-3xl font-black text-orange-500 mt-1">{{ adminStore.pendingCount }}</p>
            </div>
            <div class="w-12 h-12 bg-orange-50 rounded-xl flex items-center justify-center">
              <svg class="w-6 h-6 text-orange-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
              </svg>
            </div>
          </div>
          <p class="text-xs text-orange-400 mt-3">Validations requises</p>
        </div>

        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm hover:shadow-md transition-shadow">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm font-medium text-gray-500">Événements</p>
              <p class="text-3xl font-black text-gray-900 mt-1">{{ adminStore.totalEvents }}</p>
            </div>
            <div class="w-12 h-12 bg-green-50 rounded-xl flex items-center justify-center">
              <svg class="w-6 h-6 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/>
              </svg>
            </div>
          </div>
          <p class="text-xs text-gray-400 mt-3">Total plateforme</p>
        </div>
      </div>

      <!-- Pending organizers -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="px-6 py-4 border-b border-gray-100 flex items-center justify-between">
          <h2 class="font-bold text-gray-900">Organisateurs en attente</h2>
          <router-link to="/admin/organizers" class="text-sm text-orange-500 hover:text-orange-600 font-medium">
            Voir tout →
          </router-link>
        </div>
        <div v-if="adminStore.pendingOrganizers.length === 0" class="px-6 py-12 text-center">
          <svg class="w-12 h-12 text-gray-300 mx-auto mb-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"/>
          </svg>
          <p class="text-gray-400 text-sm">Aucune validation en attente</p>
        </div>
        <div v-else class="divide-y divide-gray-50">
          <div v-for="org in adminStore.pendingOrganizers.slice(0, 5)" :key="org.trackingId" class="px-6 py-4 flex items-center gap-4 hover:bg-gray-50/50 transition-colors">
            <div class="w-10 h-10 rounded-full bg-gradient-to-br from-orange-400 to-orange-600 flex items-center justify-center text-white font-bold text-sm flex-shrink-0">
              {{ org.firstName[0] }}{{ org.lastName[0] }}
            </div>
            <div class="flex-1 min-w-0">
              <p class="font-semibold text-gray-900 text-sm">{{ org.firstName }} {{ org.lastName }}</p>
              <p class="text-xs text-gray-400 truncate">{{ org.email }}</p>
            </div>
            <div class="flex items-center gap-2">
              <button @click="handleActivate(org.trackingId)" class="px-3 py-1.5 bg-green-500 text-white text-xs font-semibold rounded-lg hover:bg-green-600 transition-colors">
                Valider
              </button>
              <button @click="handleDeactivate(org.trackingId)" class="px-3 py-1.5 bg-red-50 text-red-500 text-xs font-semibold rounded-lg hover:bg-red-100 transition-colors">
                Refuser
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import AdminLayout from '@/layouts/AdminLayout.vue'
import { useAdminStore } from '@/stores/admin'

const adminStore = useAdminStore()

onMounted(async () => {
  await Promise.all([
    adminStore.fetchAllUsers(),
    adminStore.fetchOrganizers(),
    adminStore.fetchEvents(),
  ])
})

async function handleActivate(trackingId: string) {
  await adminStore.activateUser(trackingId)
}

async function handleDeactivate(trackingId: string) {
  await adminStore.deactivateUser(trackingId)
}
</script>
