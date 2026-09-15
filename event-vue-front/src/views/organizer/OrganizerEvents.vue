<template>
  <OrganizerLayout>
    <div class="space-y-6">
      <div>
        <h2 class="text-2xl font-black text-gray-900">Mes evenements</h2>
        <p class="text-sm text-gray-500 mt-1">Gerez et creer vos evenements</p>
      </div>

      <!-- Stats -->
      <div class="grid grid-cols-1 sm:grid-cols-3 gap-4">
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm">
          <p class="text-xs font-bold text-gray-400 uppercase tracking-wider">Total</p>
          <p class="text-3xl font-extrabold text-gray-900 mt-2">{{ events.length }}</p>
        </div>
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm">
          <p class="text-xs font-bold text-gray-400 uppercase tracking-wider">A venir</p>
          <p class="text-3xl font-extrabold text-green-600 mt-2">{{ upcomingCount }}</p>
        </div>
        <div class="bg-white rounded-2xl p-5 border border-gray-100 shadow-sm">
          <p class="text-xs font-bold text-gray-400 uppercase tracking-wider">Places totales</p>
          <p class="text-3xl font-extrabold text-orange-500 mt-2">{{ totalCapacity }}</p>
        </div>
      </div>

      <!-- Form Card (Create or Edit) -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="px-6 py-4 border-b border-gray-100 flex items-center justify-between">
          <div class="flex items-center gap-3">
            <div class="w-9 h-9 rounded-xl flex items-center justify-center" :class="editMode ? 'bg-blue-100' : 'bg-orange-100'">
              <svg v-if="editMode" class="w-5 h-5 text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/>
              </svg>
              <svg v-else class="w-5 h-5 text-orange-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
              </svg>
            </div>
            <div>
              <h3 class="text-sm font-bold text-gray-900">{{ editMode ? 'Modifier l\'evenement' : 'Nouvel evenement' }}</h3>
              <p class="text-xs text-gray-400">{{ editMode ? 'Modifiez les informations ci-dessous' : 'Remplissez les informations ci-dessous' }}</p>
            </div>
          </div>
          <button v-if="editMode" @click="cancelEdit" class="px-4 py-2 text-xs font-semibold text-gray-600 hover:bg-gray-100 rounded-xl transition-colors">
            Annuler
          </button>
        </div>

        <form @submit.prevent="editMode ? handleUpdate() : handleCreate()" class="p-6">
          <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
            <!-- Nom -->
            <div class="space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Nom de l'evenement</label>
              <div class="relative">
                <div class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A2 2 0 013 12V7a4 4 0 014-4z"/>
                  </svg>
                </div>
                <input v-model="form.name" type="text" required placeholder="Ex: Concert de charite"
                  class="w-full pl-10 pr-4 py-3 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
              </div>
            </div>

            <!-- Categorie -->
            <div class="space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Categorie</label>
              <div class="relative">
                <div class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A2 2 0 013 12V7a4 4 0 014-4z"/>
                  </svg>
                </div>
                <select v-model="form.categoryId"
                  class="w-full pl-10 pr-4 py-3 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all appearance-none">
                  <option value="">Selectionnez une categorie</option>
                  <option v-for="cat in categories" :key="cat.uuid" :value="cat.uuid">{{ cat.name }}</option>
                </select>
                <div class="absolute right-3 top-1/2 -translate-y-1/2 pointer-events-none">
                  <svg class="w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                  </svg>
                </div>
              </div>
            </div>

            <!-- Capacite -->
            <div class="space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Capacite</label>
              <div class="relative">
                <div class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0z"/>
                  </svg>
                </div>
                <input v-model.number="form.capacity" type="number" min="30" required placeholder="Min. 30"
                  class="w-full pl-10 pr-4 py-3 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
              </div>
              <p class="text-[10px] text-gray-400">Minimum 30 personnes</p>
            </div>

            <!-- Date debut -->
            <div class="space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Date et heure de debut</label>
              <div class="relative">
                <div class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                  </svg>
                </div>
                <input v-model="form.startDateTime" type="datetime-local" required
                  class="w-full pl-10 pr-4 py-3 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
              </div>
            </div>

            <!-- Date fin -->
            <div class="space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Date et heure de fin</label>
              <div class="relative">
                <div class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                  </svg>
                </div>
                <input v-model="form.endDateTime" type="datetime-local" required
                  class="w-full pl-10 pr-4 py-3 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all" />
              </div>
            </div>

            <!-- Description -->
            <div class="lg:col-span-2 space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Description</label>
              <div class="relative">
                <div class="absolute left-3 top-3 text-gray-400">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h7"/>
                  </svg>
                </div>
                <textarea v-model="form.description" required rows="3" placeholder="Decrivez votre evenement en detail..."
                  class="w-full pl-10 pr-4 py-3 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all resize-none"></textarea>
              </div>
            </div>

            <!-- Images existantes (edit mode) -->
            <div v-if="editMode && form.existingImages.length > 0" class="lg:col-span-2 space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">Images actuelles</label>
              <div class="flex gap-2 flex-wrap">
                <div v-for="(img, i) in form.existingImages" :key="i" class="relative group">
                  <img :src="img" class="w-20 h-20 rounded-lg object-cover border border-gray-200" />
                  <button type="button" @click="removeExistingImage(i)"
                    class="absolute -top-1.5 -right-1.5 w-5 h-5 bg-red-500 text-white rounded-full text-xs flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                    x
                  </button>
                </div>
              </div>
            </div>

            <!-- Nouvelles images -->
            <div class="lg:col-span-2 space-y-1.5">
              <label class="text-xs font-bold text-gray-500 uppercase tracking-wider">
                {{ editMode ? 'Ajouter des photos' : 'Photos de l\'evenement' }}
              </label>
              <label class="flex flex-col items-center justify-center w-full h-32 border-2 border-dashed border-gray-200 rounded-xl cursor-pointer hover:border-orange-400 hover:bg-orange-50/50 transition-all group">
                <div class="flex flex-col items-center gap-2">
                  <div class="w-10 h-10 bg-gray-100 group-hover:bg-orange-100 rounded-full flex items-center justify-center transition-colors">
                    <svg class="w-5 h-5 text-gray-400 group-hover:text-orange-500 transition-colors" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                    </svg>
                  </div>
                  <div class="text-center">
                    <p v-if="form.newImages.length === 0" class="text-sm font-semibold text-gray-600">
                      <span class="text-orange-500">Parcourir</span> ou glisser vos photos
                    </p>
                    <p v-else class="text-sm font-semibold text-orange-600">
                      {{ form.newImages.length }} photo(s) selectionnee(s)
                    </p>
                    <p class="text-[10px] text-gray-400 mt-0.5">PNG, JPG, WEBP (max 5 Mo)</p>
                  </div>
                </div>
                <input ref="fileInput" type="file" multiple accept="image/*" @change="handleFiles" class="hidden" />
              </label>
              <!-- Preview thumbnails -->
              <div v-if="form.newImages.length > 0" class="flex gap-2 mt-2 flex-wrap">
                <div v-for="(file, i) in form.newImages" :key="i" class="relative group">
                  <img :src="getImagePreview(file)" class="w-16 h-16 rounded-lg object-cover border border-gray-200" />
                  <button type="button" @click="removeNewImage(i)"
                    class="absolute -top-1.5 -right-1.5 w-5 h-5 bg-red-500 text-white rounded-full text-xs flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                    x
                  </button>
                </div>
              </div>
            </div>
          </div>

          <!-- Error -->
          <div v-if="formError" class="mt-4 bg-red-50 border border-red-200 text-red-700 px-4 py-3 rounded-xl text-xs font-bold">
            {{ formError }}
          </div>

          <!-- Success -->
          <div v-if="formSuccess" class="mt-4 bg-green-50 border border-green-200 text-green-700 px-4 py-3 rounded-xl text-xs font-bold">
            {{ editMode ? 'Evenement modifie avec succes !' : 'Evenement cree avec succes !' }}
          </div>

          <!-- Actions -->
          <div class="flex justify-end gap-3 mt-6 pt-4 border-t border-gray-100">
            <button type="button" @click="cancelEdit"
              class="px-5 py-2.5 text-sm font-semibold text-gray-600 hover:bg-gray-100 rounded-xl transition-colors">
              {{ editMode ? 'Annuler' : 'Reinitialiser' }}
            </button>
            <button type="submit" :disabled="submitting"
              class="px-6 py-2.5 text-white text-sm font-bold rounded-xl transition-all disabled:opacity-50 flex items-center gap-2 shadow-sm hover:shadow-md"
              :class="editMode ? 'bg-blue-500 hover:bg-blue-600' : 'bg-orange-500 hover:bg-orange-600'">
              <svg v-if="submitting" class="animate-spin h-4 w-4" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" fill="none"/>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z"/>
              </svg>
              <svg v-else class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
              </svg>
              {{ submitting ? (editMode ? 'Modification...' : 'Creation...') : (editMode ? 'Enregistrer les modifications' : 'Creer l\'evenement') }}
            </button>
          </div>
        </form>
      </div>

      <!-- Events Table -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="px-6 py-4 border-b border-gray-100">
          <h3 class="text-sm font-bold text-gray-900">Liste des evenements</h3>
        </div>
        <div class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-100">
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Evenement</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Categorie</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Date debut</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Date fin</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Capacite</th>
                <th class="text-right px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Actions</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-50">
              <tr v-for="event in events" :key="event.uuid" class="hover:bg-gray-50/50 transition-colors">
                <td class="px-6 py-4">
                  <div class="flex items-center gap-3">
                    <div v-if="event.images && event.images.length > 0" class="w-10 h-10 rounded-lg overflow-hidden flex-shrink-0">
                      <img :src="event.images[0]" class="w-full h-full object-cover" />
                    </div>
                    <div v-else class="w-10 h-10 rounded-lg bg-orange-100 flex items-center justify-center flex-shrink-0">
                      <svg class="w-5 h-5 text-orange-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                      </svg>
                    </div>
                    <div>
                      <p class="font-semibold text-gray-900 text-sm">{{ event.name }}</p>
                      <p class="text-xs text-gray-400 truncate max-w-[200px]">{{ event.description }}</p>
                    </div>
                  </div>
                </td>
                <td class="px-6 py-4">
                  <span v-if="event.categoryName" class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-orange-50 text-orange-600">
                    {{ event.categoryName }}
                  </span>
                  <span v-else class="text-xs text-gray-400">-</span>
                </td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ formatDate(event.startDateTime) }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ formatDate(event.endDateTime) }}</td>
                <td class="px-6 py-4 text-sm text-gray-500">{{ event.capacity }}</td>
                <td class="px-6 py-4 text-right">
                  <div class="flex items-center justify-end gap-2">
                    <button @click="startEdit(event)"
                      class="px-3 py-1.5 bg-blue-50 text-blue-500 text-xs font-semibold rounded-lg hover:bg-blue-100 transition-colors">
                      Modifier
                    </button>
                    <button @click="confirmDelete(event)"
                      class="px-3 py-1.5 bg-red-50 text-red-500 text-xs font-semibold rounded-lg hover:bg-red-100 transition-colors">
                      Supprimer
                    </button>
                  </div>
                </td>
              </tr>
              <tr v-if="events.length === 0 && !loading">
                <td colspan="6" class="px-6 py-12 text-center text-gray-400 text-sm">
                  Aucun evenement pour le moment.
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- Delete Modal -->
      <div v-if="showDeleteModal" class="fixed inset-0 z-50 flex items-center justify-center bg-black/50" @click.self="showDeleteModal = false">
        <div class="bg-white rounded-2xl p-6 max-w-sm w-full mx-4 shadow-2xl">
          <h3 class="font-bold text-gray-900 text-lg mb-2">Supprimer l'evenement</h3>
          <p class="text-sm text-gray-500 mb-6">Voulez-vous vraiment supprimer <strong>{{ eventToDelete?.name }}</strong> ? Cette action est irreversible.</p>
          <div class="flex gap-3 justify-end">
            <button @click="showDeleteModal = false" class="px-4 py-2 text-sm font-medium text-gray-600 hover:bg-gray-100 rounded-lg transition-colors">Annuler</button>
            <button @click="handleDelete" class="px-4 py-2 text-sm font-semibold text-white bg-red-500 rounded-lg hover:bg-red-600 transition-colors">Supprimer</button>
          </div>
        </div>
      </div>
    </div>
  </OrganizerLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import OrganizerLayout from '@/layouts/OrganizerLayout.vue'
import { useAuthStore } from '@/stores/auth'
import { useCategoryStore } from '@/stores/category'
import { eventService, type EventResponse } from '@/services/event.service'

const authStore = useAuthStore()
const categoryStore = useCategoryStore()
const categories = computed(() => categoryStore.categories || [])
const events = ref<EventResponse[]>([])
const loading = ref(false)
const showDeleteModal = ref(false)
const eventToDelete = ref<EventResponse | null>(null)
const editMode = ref(false)
const editingTrackingId = ref('')
const submitting = ref(false)
const formError = ref('')
const formSuccess = ref(false)
const fileInput = ref<HTMLInputElement | null>(null)

const form = ref({
  name: '',
  description: '',
  capacity: 30,
  startDateTime: '',
  endDateTime: '',
  categoryId: '',
  existingImages: [] as string[],
  newImages: [] as File[],
})

const imagePreviews = ref<Map<number, string>>(new Map())

function getImagePreview(file: File): string {
  const idx = form.value.newImages.indexOf(file)
  if (idx === -1) return ''
  if (!imagePreviews.value.has(idx)) {
    imagePreviews.value.set(idx, URL.createObjectURL(file))
  }
  return imagePreviews.value.get(idx)!
}

function removeNewImage(index: number) {
  URL.revokeObjectURL(imagePreviews.value.get(index) || '')
  imagePreviews.value.delete(index)
  form.value.newImages.splice(index, 1)
}

function removeExistingImage(index: number) {
  form.value.existingImages.splice(index, 1)
}

const upcomingCount = computed(() => {
  const now = new Date()
  return events.value.filter(e => new Date(e.startDateTime) > now).length
})

const totalCapacity = computed(() => events.value.reduce((sum, e) => sum + e.capacity, 0))

onMounted(() => {
  loadEvents()
  categoryStore.getCategories()
})

async function loadEvents() {
  loading.value = true
  try {
    const trackingId = authStore.user?.trackingId
    if (trackingId) {
      events.value = await eventService.getEventsByOrganizer(trackingId)
    }
  } catch (err: any) {
    console.error('Erreur chargement evenements:', err)
  } finally {
    loading.value = false
  }
}

function formatDate(dateStr: string) {
  if (!dateStr) return '-'
  return new Date(dateStr).toLocaleDateString('fr-FR', { day: '2-digit', month: 'short', year: 'numeric', hour: '2-digit', minute: '2-digit' })
}

function toDatetimeLocal(dateStr: string): string {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const hours = String(d.getHours()).padStart(2, '0')
  const minutes = String(d.getMinutes()).padStart(2, '0')
  return `${year}-${month}-${day}T${hours}:${minutes}`
}

function handleFiles(e: Event) {
  const input = e.target as HTMLInputElement
  if (input.files) {
    form.value.newImages = [...form.value.newImages, ...Array.from(input.files)]
  }
}

function resetForm() {
  form.value = { name: '', description: '', capacity: 30, startDateTime: '', endDateTime: '', categoryId: '', existingImages: [], newImages: [] }
  imagePreviews.value.clear()
  formError.value = ''
  formSuccess.value = false
}

function cancelEdit() {
  editMode.value = false
  editingTrackingId.value = ''
  resetForm()
}

function startEdit(event: EventResponse) {
  editMode.value = true
  editingTrackingId.value = event.uuid
  form.value = {
    name: event.name,
    description: event.description,
    capacity: event.capacity,
    startDateTime: toDatetimeLocal(event.startDateTime),
    endDateTime: toDatetimeLocal(event.endDateTime),
    categoryId: event.categoryId || '',
    existingImages: [...(event.images || [])],
    newImages: [],
  }
  imagePreviews.value.clear()
  formError.value = ''
  formSuccess.value = false
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

function buildFormData(): FormData {
  const fd = new FormData()
  fd.append('name', form.value.name)
  fd.append('description', form.value.description)
  fd.append('capacity', String(form.value.capacity))
  fd.append('startDateTime', form.value.startDateTime)
  fd.append('endDateTime', form.value.endDateTime)
  if (form.value.categoryId) {
    fd.append('categoryId', form.value.categoryId)
  }
  if (editMode.value) {
    for (const url of form.value.existingImages) {
      fd.append('keptImages', url)
    }
  }
  for (const file of form.value.newImages) {
    fd.append('images', file)
  }
  return fd
}

async function handleCreate() {
  submitting.value = true
  formError.value = ''
  formSuccess.value = false
  try {
    const fd = buildFormData()
    fd.append('organizerId', authStore.user?.trackingId || '')

    await eventService.createEvent(fd)
    resetForm()
    formSuccess.value = true
    setTimeout(() => { formSuccess.value = false }, 4000)
    await loadEvents()
  } catch (err: any) {
    formError.value = err.response?.data?.message || "Erreur lors de la creation de l'evenement"
  } finally {
    submitting.value = false
  }
}

async function handleUpdate() {
  submitting.value = true
  formError.value = ''
  formSuccess.value = false
  try {
    const fd = buildFormData()
    await eventService.updateEvent(editingTrackingId.value, fd)
    editMode.value = false
    editingTrackingId.value = ''
    resetForm()
    formSuccess.value = true
    setTimeout(() => { formSuccess.value = false }, 4000)
    await loadEvents()
  } catch (err: any) {
    formError.value = err.response?.data?.message || "Erreur lors de la modification de l'evenement"
  } finally {
    submitting.value = false
  }
}

function confirmDelete(event: EventResponse) {
  eventToDelete.value = event
  showDeleteModal.value = true
}

async function handleDelete() {
  if (!eventToDelete.value) return
  try {
    await eventService.deleteEvent(eventToDelete.value.uuid)
    showDeleteModal.value = false
    eventToDelete.value = null
    await loadEvents()
  } catch (err: any) {
    console.error('Erreur suppression:', err)
  }
}
</script>
