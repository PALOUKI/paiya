<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Header -->
      <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h2 class="text-2xl font-black text-gray-900">Organisateurs</h2>
          <p class="text-sm text-gray-500 mt-1">Gérez les inscriptions des organisateurs</p>
        </div>
      </div>

      <!-- Tabs -->
      <div class="flex gap-1 bg-gray-100 p-1 rounded-xl w-fit">
        <button
          v-for="tab in tabs"
          :key="tab.key"
          @click="activeTab = tab.key"
          class="px-4 py-2 rounded-lg text-sm font-semibold transition-all duration-200"
          :class="activeTab === tab.key ? 'bg-white text-orange-500 shadow-sm' : 'text-gray-500 hover:text-gray-700'"
        >
          {{ tab.label }}
          <span v-if="tab.count !== undefined" class="ml-1.5 text-xs opacity-60">({{ tab.count }})</span>
        </button>
      </div>

      <!-- Search -->
      <div class="relative max-w-md">
        <svg class="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/>
        </svg>
        <input v-model="search" type="text" placeholder="Rechercher un organisateur..." class="w-full pl-10 pr-4 py-2.5 bg-white border border-gray-200 rounded-xl text-sm focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
      </div>

      <!-- Table -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-100">
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Nom</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Email</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Téléphone</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Pays</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Statut</th>
                <th class="text-right px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Actions</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-50">
              <tr v-for="org in filteredOrganizers" :key="org.trackingId" class="hover:bg-gray-50/50 transition-colors">
                <td class="px-6 py-4">
                  <div class="flex items-center gap-3">
                    <div class="w-9 h-9 rounded-full bg-gradient-to-br from-orange-400 to-orange-600 flex items-center justify-center text-white font-bold text-xs flex-shrink-0">
                      {{ org.firstName[0] }}{{ org.lastName[0] }}
                    </div>
                    <span class="font-semibold text-gray-900 text-sm">{{ org.firstName }} {{ org.lastName }}</span>
                  </div>
                </td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ org.email }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ org.phone }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ org.country || '-' }}</td>
                <td class="px-6 py-4">
                  <span :class="org.actif ? 'bg-green-50 text-green-600' : 'bg-orange-50 text-orange-600'" class="px-2.5 py-1 rounded-full text-xs font-semibold">
                    {{ org.actif ? 'Actif' : 'En attente' }}
                  </span>
                </td>
                <td class="px-6 py-4 text-right">
                  <button
                    v-if="!org.actif"
                    @click="activate(org.trackingId)"
                    class="px-3 py-1.5 bg-green-500 text-white text-xs font-semibold rounded-lg hover:bg-green-600 transition-colors mr-2"
                  >
                    Valider
                  </button>
                  <button
                    v-if="org.actif"
                    @click="deactivate(org.trackingId)"
                    class="px-3 py-1.5 bg-red-50 text-red-500 text-xs font-semibold rounded-lg hover:bg-red-100 transition-colors"
                  >
                    Désactiver
                  </button>
                </td>
              </tr>
              <tr v-if="filteredOrganizers.length === 0">
                <td colspan="6" class="px-6 py-12 text-center text-gray-400 text-sm">
                  Aucun organisateur trouvé
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import AdminLayout from '@/layouts/AdminLayout.vue'
import { useAdminStore } from '@/stores/admin'

const adminStore = useAdminStore()
const activeTab = ref('pending')
const search = ref('')

const tabs = computed(() => [
  { key: 'pending', label: 'En attente', count: adminStore.pendingOrganizers.length },
  { key: 'active', label: 'Actifs', count: adminStore.activeOrganizers },
  { key: 'all', label: 'Tous', count: adminStore.totalOrganizers },
])

const filteredOrganizers = computed(() => {
  let list = adminStore.organizers
  if (activeTab.value === 'pending') list = list.filter(o => !o.actif)
  else if (activeTab.value === 'active') list = list.filter(o => o.actif)
  
  if (search.value) {
    const q = search.value.toLowerCase()
    list = list.filter(o =>
      o.firstName.toLowerCase().includes(q) ||
      o.lastName.toLowerCase().includes(q) ||
      o.email.toLowerCase().includes(q)
    )
  }
  return list
})

onMounted(() => adminStore.fetchOrganizers())

async function activate(trackingId: string) {
  await adminStore.activateUser(trackingId)
}

async function deactivate(trackingId: string) {
  await adminStore.deactivateUser(trackingId)
}
</script>
