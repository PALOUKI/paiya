<template>
  <AdminLayout>
    <div class="space-y-6">
      <div>
        <h2 class="text-2xl font-black text-gray-900">Categories d'evenements</h2>
        <p class="text-sm text-gray-500 mt-1">Gerez les categories disponibles pour les evenements</p>
      </div>

      <!-- Add Category -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm p-6">
        <form @submit.prevent="handleCreate" class="flex items-center gap-3">
          <div class="relative flex-1 max-w-md">
            <div class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A2 2 0 013 12V7a4 4 0 014-4z"/>
              </svg>
            </div>
            <input
              v-model="newCategoryName"
              type="text"
              required
              placeholder="Nouvelle categorie..."
              class="w-full pl-10 pr-4 py-2.5 bg-gray-50 border border-gray-200 rounded-xl text-sm text-gray-900 placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500 transition-all"
            />
          </div>
          <button
            type="submit"
            :disabled="creating || !newCategoryName.trim()"
            class="px-4 py-2.5 bg-orange-500 text-white text-sm font-semibold rounded-xl hover:bg-orange-600 transition-colors disabled:opacity-50 flex items-center gap-2"
          >
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
            </svg>
            Ajouter
          </button>
        </form>
      </div>

      <!-- Table -->
      <div class="bg-white rounded-2xl border border-gray-100 shadow-sm overflow-hidden">
        <div class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-100">
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Nom</th>
                <th class="text-left px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Identifiant</th>
                <th class="text-right px-6 py-3 text-xs font-semibold text-gray-400 uppercase tracking-wider">Actions</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-50">
              <tr v-for="cat in categories" :key="cat.uuid" class="hover:bg-gray-50/50 transition-colors">
                <td class="px-6 py-4">
                  <div v-if="editingId === cat.uuid" class="flex items-center gap-2">
                    <input
                      v-model="editName"
                      type="text"
                      class="flex-1 px-3 py-1.5 bg-gray-50 border border-gray-200 rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-orange-500/20 focus:border-orange-500"
                      @keyup.enter="handleUpdate(cat.uuid)"
                      @keyup.escape="cancelEdit"
                    />
                    <button @click="handleUpdate(cat.uuid)" class="px-3 py-1.5 bg-green-500 text-white text-xs font-semibold rounded-lg hover:bg-green-600 transition-colors">
                      Sauver
                    </button>
                    <button @click="cancelEdit" class="px-3 py-1.5 bg-gray-100 text-gray-600 text-xs font-semibold rounded-lg hover:bg-gray-200 transition-colors">
                      Annuler
                    </button>
                  </div>
                  <div v-else class="flex items-center gap-3">
                    <div class="w-8 h-8 rounded-lg bg-orange-100 flex items-center justify-center flex-shrink-0">
                      <svg class="w-4 h-4 text-orange-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A2 2 0 013 12V7a4 4 0 014-4z"/>
                      </svg>
                    </div>
                    <span class="font-semibold text-gray-900 text-sm">{{ cat.name }}</span>
                  </div>
                </td>
                <td class="px-6 py-4 text-xs text-gray-400 font-mono">{{ cat.uuid }}</td>
                <td class="px-6 py-4 text-right">
                  <div v-if="editingId !== cat.uuid" class="flex items-center justify-end gap-2">
                    <button
                      @click="startEdit(cat)"
                      class="px-3 py-1.5 bg-blue-50 text-blue-500 text-xs font-semibold rounded-lg hover:bg-blue-100 transition-colors"
                    >
                      Modifier
                    </button>
                    <button
                      @click="confirmDelete(cat)"
                      class="px-3 py-1.5 bg-red-50 text-red-500 text-xs font-semibold rounded-lg hover:bg-red-100 transition-colors"
                    >
                      Supprimer
                    </button>
                  </div>
                </td>
              </tr>
              <tr v-if="categories.length === 0 && !loading">
                <td colspan="3" class="px-6 py-12 text-center text-gray-400 text-sm">
                  Aucune categorie.
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- Delete Modal -->
      <div v-if="showDeleteModal" class="fixed inset-0 z-50 flex items-center justify-center bg-black/50" @click.self="showDeleteModal = false">
        <div class="bg-white rounded-2xl p-6 max-w-sm w-full mx-4 shadow-2xl">
          <h3 class="font-bold text-gray-900 text-lg mb-2">Supprimer la categorie</h3>
          <p class="text-sm text-gray-500 mb-6">
            Voulez-vous vraiment supprimer <strong>{{ categoryToDelete?.name }}</strong> ?
            <br/><span class="text-xs text-gray-400">Les evenements existants avec cette categorie ne seront pas supprimes.</span>
          </p>
          <div class="flex gap-3 justify-end">
            <button @click="showDeleteModal = false" class="px-4 py-2 text-sm font-medium text-gray-600 hover:bg-gray-100 rounded-lg transition-colors">Annuler</button>
            <button @click="handleDelete" class="px-4 py-2 text-sm font-semibold text-white bg-red-500 rounded-lg hover:bg-red-600 transition-colors">Supprimer</button>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import AdminLayout from '@/layouts/AdminLayout.vue'
import { useCategoryStore } from '@/stores/category'
import type { Category } from '@/interfaces/category'

const categoryStore = useCategoryStore()
const categories = computed(() => categoryStore.categories || [])
const loading = computed(() => categoryStore.loading)

const newCategoryName = ref('')
const creating = ref(false)

const editingId = ref<string | null>(null)
const editName = ref('')

const showDeleteModal = ref(false)
const categoryToDelete = ref<Category | null>(null)

onMounted(() => {
  categoryStore.getCategories()
})

function startEdit(cat: Category) {
  editingId.value = cat.uuid
  editName.value = cat.name
}

function cancelEdit() {
  editingId.value = null
  editName.value = ''
}

async function handleCreate() {
  if (!newCategoryName.value.trim()) return
  creating.value = true
  try {
    await categoryStore.createCategory(newCategoryName.value.trim())
    newCategoryName.value = ''
  } catch (err) {
    console.error('Erreur creation categorie:', err)
  } finally {
    creating.value = false
  }
}

async function handleUpdate(trackingId: string) {
  if (!editName.value.trim()) return
  try {
    await categoryStore.updateCategory(trackingId, editName.value.trim())
    editingId.value = null
    editName.value = ''
  } catch (err) {
    console.error('Erreur modification categorie:', err)
  }
}

function confirmDelete(cat: Category) {
  categoryToDelete.value = cat
  showDeleteModal.value = true
}

async function handleDelete() {
  if (!categoryToDelete.value) return
  try {
    await categoryStore.deleteCategory(categoryToDelete.value.uuid)
    showDeleteModal.value = false
    categoryToDelete.value = null
  } catch (err) {
    console.error('Erreur suppression categorie:', err)
  }
}
</script>
