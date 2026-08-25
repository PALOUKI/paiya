<template>
  <AdminLayout>
    <div class="space-y-6">
      <div>
        <h2 class="text-2xl font-black text-gray-900">Événements</h2>
        <p class="text-sm text-gray-500 mt-1">Gérez tous les événements de la plateforme</p>
      </div>

      <!-- Search -->
      <div class="relative max-w-md">
        <svg class="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/>
        </svg>
        <input v-model="search" type="text" placeholder="Rechercher un événement..." class="w-full pl-10 pr-4 py-2.5 bg-white border border-gray-200 rounded-xl text-sm focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
      </div>

      <!-- Table -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-100">
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Événement</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Organisateur</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Date début</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Date fin</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Capacité</th>
                <th class="text-right px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Actions</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-50">
              <tr v-for="event in filteredEvents" :key="event.trackingId" class="hover:bg-gray-50/50 transition-colors">
                <td class="px-6 py-4">
                  <div class="flex items-center gap-3">
                    <div v-if="event.images && event.images.length > 0" class="w-10 h-10 rounded-lg overflow-hidden flex-shrink-0">
                      <img :src="event.images[0]" class="w-full h-full object-cover" />
                    </div>
                    <div v-else class="w-10 h-10 rounded-lg bg-gray-100 flex items-center justify-center flex-shrink-0">
                      <svg class="w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                      </svg>
                    </div>
                    <span class="font-semibold text-gray-900 text-sm">{{ event.name }}</span>
                  </div>
                </td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ event.organizerName || '-' }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ formatDate(event.startDateTime) }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ formatDate(event.endDateTime) }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ event.capacity }}</td>
                <td class="px-6 py-4 text-right">
                  <button
                    @click="confirmDelete(event)"
                    class="px-3 py-1.5 bg-red-50 text-red-500 text-xs font-semibold rounded-lg hover:bg-red-100 transition-colors"
                  >
                    Supprimer
                  </button>
                </td>
              </tr>
              <tr v-if="filteredEvents.length === 0">
                <td colspan="6" class="px-6 py-12 text-center text-gray-400 text-sm">
                  Aucun événement trouvé
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- Delete Modal -->
      <div v-if="showDeleteModal" class="fixed inset-0 z-50 flex items-center justify-center bg-black/50" @click.self="showDeleteModal = false">
        <div class="bg-white rounded-2xl p-6 max-w-sm w-full mx-4 shadow-2xl">
          <h3 class="font-bold text-gray-900 text-lg mb-2">Supprimer l'événement</h3>
          <p class="text-sm text-gray-500 mb-6">Voulez-vous vraiment supprimer <strong>{{ eventToDelete?.name }}</strong> ? Cette action est irréversible.</p>
          <div class="flex gap-3 justify-end">
            <button @click="showDeleteModal = false" class="px-4 py-2 text-sm font-medium text-gray-600 hover:bg-gray-100 rounded-lg transition-colors">
              Annuler
            </button>
            <button @click="handleDelete" class="px-4 py-2 text-sm font-semibold text-white bg-red-500 rounded-lg hover:bg-red-600 transition-colors">
              Supprimer
            </button>
          </div>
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
const showDeleteModal = ref(false)
const eventToDelete = ref<any>(null)

const filteredEvents = computed(() => {
  if (!search.value) return adminStore.events
  const q = search.value.toLowerCase()
  return adminStore.events.filter((e: any) =>
    e.name.toLowerCase().includes(q) ||
    (e.organizerName && e.organizerName.toLowerCase().includes(q))
  )
})

onMounted(() => adminStore.fetchEvents())

function formatDate(dateStr: string) {
  if (!dateStr) return '-'
  return new Date(dateStr).toLocaleDateString('fr-FR', { day: '2-digit', month: 'short', year: 'numeric' })
}

function confirmDelete(event: any) {
  eventToDelete.value = event
  showDeleteModal.value = true
}

async function handleDelete() {
  if (eventToDelete.value) {
    await adminStore.deleteEvent(eventToDelete.value.trackingId)
    showDeleteModal.value = false
    eventToDelete.value = null
  }
}
</script>
