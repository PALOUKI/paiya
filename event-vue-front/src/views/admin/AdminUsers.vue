<template>
  <AdminLayout>
    <div class="space-y-6">
      <div>
        <h2 class="text-2xl font-black text-gray-900">Utilisateurs</h2>
        <p class="text-sm text-gray-500 mt-1">Vue d'ensemble de tous les utilisateurs</p>
      </div>

      <!-- Search -->
      <div class="relative max-w-md">
        <svg class="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/>
        </svg>
        <input v-model="search" type="text" placeholder="Rechercher un utilisateur..." class="w-full pl-10 pr-4 py-2.5 bg-white border border-gray-200 rounded-xl text-sm focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
      </div>

      <!-- Table -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-100">
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Nom</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Email</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Rôle</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Pays</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Statut</th>
                <th class="text-right px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Actions</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-50">
              <tr v-for="user in filteredUsers" :key="user.trackingId" class="hover:bg-gray-50/50 transition-colors">
                <td class="px-6 py-4">
                  <div class="flex items-center gap-3">
                    <div class="w-9 h-9 rounded-full flex items-center justify-center text-white font-bold text-xs flex-shrink-0" :class="roleColor(user.role)">
                      {{ user.firstName[0] }}{{ user.lastName[0] }}
                    </div>
                    <span class="font-semibold text-gray-900 text-sm">{{ user.firstName }} {{ user.lastName }}</span>
                  </div>
                </td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ user.email }}</td>
                <td class="px-6 py-4">
                  <span :class="roleBadge(user.role)" class="px-2.5 py-1 rounded-full text-xs font-semibold">
                    {{ roleLabel(user.role) }}
                  </span>
                </td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ user.country || '-' }}</td>
                <td class="px-6 py-4">
                  <span :class="user.actif ? 'bg-green-50 text-green-600' : 'bg-orange-50 text-orange-600'" class="px-2.5 py-1 rounded-full text-xs font-semibold">
                    {{ user.actif ? 'Actif' : 'Inactif' }}
                  </span>
                </td>
                <td class="px-6 py-4 text-right">
                  <button
                    v-if="!user.actif && user.role !== 'TITAN_ADMIN'"
                    @click="activate(user.trackingId)"
                    class="px-3 py-1.5 bg-green-500 text-white text-xs font-semibold rounded-lg hover:bg-green-600 transition-colors mr-2"
                  >
                    Activer
                  </button>
                  <button
                    v-if="user.actif && user.role !== 'TITAN_ADMIN'"
                    @click="deactivate(user.trackingId)"
                    class="px-3 py-1.5 bg-red-50 text-red-500 text-xs font-semibold rounded-lg hover:bg-red-100 transition-colors"
                  >
                    Désactiver
                  </button>
                </td>
              </tr>
              <tr v-if="filteredUsers.length === 0">
                <td colspan="6" class="px-6 py-12 text-center text-gray-400 text-sm">
                  Aucun utilisateur trouvé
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
const search = ref('')

const filteredUsers = computed(() => {
  if (!search.value) return adminStore.users
  const q = search.value.toLowerCase()
  return adminStore.users.filter(u =>
    u.firstName.toLowerCase().includes(q) ||
    u.lastName.toLowerCase().includes(q) ||
    u.email.toLowerCase().includes(q)
  )
})

onMounted(() => adminStore.fetchAllUsers())

function roleLabel(role: string) {
  const labels: Record<string, string> = { TITAN_ADMIN: 'Admin Titan', ADMIN_EVENT: 'Admin Event', USER: 'Utilisateur' }
  return labels[role] || role
}

function roleColor(role: string) {
  const colors: Record<string, string> = { TITAN_ADMIN: 'bg-purple-500', ADMIN_EVENT: 'bg-orange-500', USER: 'bg-blue-500' }
  return colors[role] || 'bg-gray-500'
}

function roleBadge(role: string) {
  const badges: Record<string, string> = { TITAN_ADMIN: 'bg-purple-50 text-purple-600', ADMIN_EVENT: 'bg-orange-50 text-orange-600', USER: 'bg-blue-50 text-blue-600' }
  return badges[role] || 'bg-gray-50 text-gray-600'
}

async function activate(trackingId: string) {
  await adminStore.activateUser(trackingId)
}

async function deactivate(trackingId: string) {
  await adminStore.deactivateUser(trackingId)
}
</script>
