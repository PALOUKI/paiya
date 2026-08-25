<template>
  <div class="bg-bg min-h-screen font-sans antialiased text-on-primary pt-24 lg:pt-32 pb-20">
    <div class="max-w-[105rem] mx-auto px-8 lg:px-12">
      <!-- Header -->
      <div class="mb-12">
        <p class="text-[10px] font-bold uppercase tracking-[0.32em] text-on-primary/30">
          Billetterie
        </p>
      </div>

      <!-- Loading -->
      <div v-if="loading" class="flex justify-center py-20">
        <LoadingWave />
      </div>

      <!-- Error -->
      <div v-else-if="error" class="text-center py-20">
        <p class="text-red-500 font-bold uppercase tracking-widest text-sm">{{ error }}</p>
      </div>

      <!-- Empty -->
      <div v-else-if="tickets.length === 0 && !loading"
        class="text-center py-20 bg-white rounded-[3rem] border border-dashed border-gray-200">
        <div class="text-5xl mb-6 opacity-30">
          <svg class="w-16 h-16 mx-auto text-gray-300" fill="none" stroke="currentColor" stroke-width="1.5" viewBox="0 0 24 24">
            <path d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z" />
          </svg>
        </div>
        <p class="text-on-primary/40 font-bold uppercase tracking-widest text-xs">
          Aucun ticket acheté pour le moment
        </p>
        <router-link to="/events"
          class="inline-block mt-6 px-8 py-4 bg-on-primary text-white text-[11px] font-bold uppercase tracking-widest rounded-full hover:shadow-xl transition-all">
          Découvrir des événements
        </router-link>
      </div>

      <!-- Tickets Grid -->
      <div v-else>
        <div class="flex items-center justify-between mb-8">
          <h2 class="text-2xl font-extrabold text-on-primary italic tracking-tight">
            Mes <span class="text-primary italic">Tickets</span>
          </h2>
          <span class="text-[10px] font-black uppercase tracking-widest text-on-primary/30">
            {{ totalElements }} résultat(s)
          </span>
        </div>

        <div class="grid gap-8 sm:grid-cols-2 lg:grid-cols-3">
        <div v-for="ticket in tickets" :key="ticket.ticketTrackingId"
          class="bg-white rounded-[2.5rem] border border-gray-100 overflow-hidden transition-all duration-300 hover:shadow-xl hover:-translate-y-1">
          <!-- QR Code (clickable) -->
          <button @click="openQR(ticket)"
            class="w-full bg-gray-50 p-6 flex items-center justify-center border-b border-gray-100 cursor-pointer hover:bg-gray-100 transition-colors group">
            <img :src="ticket.qrCodeUrl" :alt="'QR Code ' + ticket.voucherCode"
              class="w-40 h-40 object-contain rounded-2xl transition-transform duration-300 group-hover:scale-105" />
          </button>

          <!-- Info -->
          <div class="p-6 space-y-4">
            <div class="flex items-center justify-between">
              <span :class="[
                'px-3 py-1 rounded-full text-[9px] font-black uppercase tracking-widest border',
                ticket.status === 'ACTIVE'
                  ? 'bg-green-50 text-green-700 border-green-200'
                  : 'bg-red-50 text-red-700 border-red-200',
              ]">
                {{ ticket.status === 'ACTIVE' ? 'Actif' : 'Inactif' }}
              </span>
              <span class="px-3 py-1 rounded-full bg-primary/5 text-primary text-[9px] font-black uppercase tracking-widest border border-primary/10">
                {{ ticket.type }}
              </span>
            </div>

            <div>
              <p class="text-[10px] font-bold text-on-primary/30 uppercase tracking-widest mb-1">Code voucher</p>
              <p class="text-lg font-black text-on-primary tracking-tight font-mono">{{ ticket.voucherCode }}</p>
            </div>

            <div class="flex justify-between items-end pt-2 border-t border-gray-50">
              <div>
                <p class="text-[10px] font-bold text-on-primary/30 uppercase tracking-widest">Acheté par</p>
                <p class="text-sm font-bold text-on-primary">{{ ticket.buyerName }}</p>
              </div>
              <div class="text-right">
                <p class="text-[10px] font-bold text-on-primary/30 uppercase tracking-widest">Prix</p>
                <p class="text-xl font-black text-primary">{{ ticket.prixTotal.toLocaleString() }} <span class="text-[10px]">FCFA</span></p>
              </div>
            </div>

            <div class="text-[10px] font-bold text-on-primary/20 uppercase tracking-widest pt-1">
              {{ ticket.nombreTicketAchete }} billet(s) &middot; {{ ticket.prixUnitaire.toLocaleString() }} FCFA / unité
            </div>

            <button @click="openQR(ticket)"
              class="w-full py-3 text-[10px] font-bold uppercase tracking-widest text-primary border-2 border-primary/20 rounded-full hover:bg-primary hover:text-white hover:border-primary transition-all duration-300">
              Voir le QR Code
            </button>
          </div>
        </div>
        </div>

        <!-- Pagination -->
        <div v-if="totalPages > 1"
          class="flex items-center justify-center gap-6 pt-12 pb-4 border-t border-gray-100">
          <button @click="prevPage" :disabled="currentPage <= 0"
            class="flex items-center gap-2 px-8 py-4 rounded-2xl text-sm font-black uppercase tracking-widest transition-all duration-300 disabled:opacity-30 disabled:cursor-not-allowed enabled:hover:bg-gray-50 enabled:active:scale-95">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
              <path d="m15 18-6-6 6-6" />
            </svg>
            Précédent
          </button>

          <div class="flex items-center gap-2">
            <button v-for="p in totalPages" :key="p" @click="goToPage(p - 1)"
              :class="[
                'w-12 h-12 rounded-xl text-sm font-black transition-all duration-300',
                currentPage === p - 1
                  ? 'bg-on-primary text-white shadow-xl scale-110'
                  : 'bg-white text-on-primary border border-gray-100 hover:border-primary/30',
              ]">
              {{ p }}
            </button>
          </div>

          <button @click="nextPage" :disabled="currentPage >= totalPages - 1"
            class="flex items-center gap-2 px-8 py-4 rounded-2xl text-sm font-black uppercase tracking-widest transition-all duration-300 disabled:opacity-30 disabled:cursor-not-allowed enabled:hover:bg-gray-50 enabled:active:scale-95">
            Suivant
            <svg class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
              <path d="m9 18 6-6-6-6" />
            </svg>
          </button>
        </div>
      </div>
    </div>

    <!-- QR Code Modal -->
    <Teleport to="body">
      <div v-if="selectedTicket"
        class="fixed inset-0 z-[200] flex items-center justify-center p-4"
        @keydown.escape="closeQR">
        <div class="absolute inset-0 bg-black/50 backdrop-blur-sm" @click="closeQR"></div>
        <div class="relative bg-white rounded-[2.5rem] p-8 md:p-12 max-w-lg w-full shadow-2xl animate-rise text-center">
          <button @click="closeQR"
            class="absolute top-4 right-4 w-10 h-10 rounded-xl bg-gray-100 hover:bg-gray-200 flex items-center justify-center transition-colors">
            <svg class="w-5 h-5 text-on-primary" fill="none" stroke="currentColor" stroke-width="3" viewBox="0 0 24 24">
              <path d="M18 6 6 18M6 6l12 12" />
            </svg>
          </button>

          <div class="w-16 h-16 rounded-2xl bg-primary/10 flex items-center justify-center text-primary mx-auto mb-4">
            <svg class="w-8 h-8" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
              <rect x="3" y="3" width="7" height="7" />
              <rect x="14" y="3" width="7" height="7" />
              <rect x="14" y="14" width="7" height="7" />
              <rect x="3" y="14" width="7" height="7" />
            </svg>
          </div>

          <h3 class="text-2xl font-black text-on-primary mb-2">QR Code</h3>
          <p class="text-on-primary/50 font-medium mb-2">{{ selectedTicket.type }} &mdash; <span class="font-mono">{{ selectedTicket.voucherCode }}</span></p>
          <p :class="[
            'inline-block px-3 py-1 rounded-full text-[9px] font-black uppercase tracking-widest border mb-6',
            selectedTicket.status === 'ACTIVE'
              ? 'bg-green-50 text-green-700 border-green-200'
              : 'bg-red-50 text-red-700 border-red-200',
          ]">
            {{ selectedTicket.status === 'ACTIVE' ? 'Actif' : 'Inactif' }}
          </p>

          <div class="bg-gray-50 rounded-[2rem] p-6 mb-6 inline-block">
            <img :src="selectedTicket.qrCodeUrl" :alt="'QR Code ' + selectedTicket.voucherCode"
              class="w-56 h-56 md:w-64 md:h-64 object-contain rounded-2xl" />
          </div>

          <button @click="downloadQR"
            :disabled="downloading"
            class="group relative w-full px-8 py-4 text-[11px] font-bold uppercase tracking-widest border-2 border-on-primary text-on-primary rounded-full overflow-hidden transition-all duration-300 disabled:opacity-40 disabled:cursor-not-allowed">
            <span class="relative z-10 group-hover:text-white transition-colors duration-300 flex items-center justify-center gap-3">
              <svg v-if="downloading" class="animate-spin h-5 w-5" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" fill="none" />
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" />
              </svg>
              <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="2.5" viewBox="0 0 24 24">
                <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4M7 10l5 5 5-5M12 15V3" />
              </svg>
              {{ downloading ? 'TÉLÉCHARGEMENT...' : 'TÉLÉCHARGER LE QR CODE' }}
            </span>
            <div class="absolute inset-0 bg-on-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"></div>
          </button>
        </div>
      </div>
    </Teleport>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useAuthStore } from '@/stores/auth'
import { ticketService } from '@/services/ticket.service'
import LoadingWave from '../components/LoadingWave.vue'

const authStore = useAuthStore()

const tickets = ref<any[]>([])
const loading = ref(false)
const error = ref<string | null>(null)
const currentPage = ref(0)
const totalPages = ref(0)
const totalElements = ref(0)

const selectedTicket = ref<any | null>(null)
const downloading = ref(false)

const fetchTickets = async (page = 0) => {
  if (!authStore.user) return
  loading.value = true
  error.value = null
  try {
    const result = await ticketService.getMyPurchasedTickets(authStore.user.trackingId, page, 12)
    tickets.value = result.content
    currentPage.value = result.pageNumber
    totalPages.value = result.totalPages
    totalElements.value = result.totalElements
  } catch {
    error.value = 'Impossible de charger vos tickets'
  } finally {
    loading.value = false
  }
}

const prevPage = () => {
  if (currentPage.value > 0) {
    fetchTickets(currentPage.value - 1)
    window.scrollTo({ top: 0, behavior: 'smooth' })
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value - 1) {
    fetchTickets(currentPage.value + 1)
    window.scrollTo({ top: 0, behavior: 'smooth' })
  }
}

const goToPage = (page: number) => {
  fetchTickets(page)
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const openQR = (ticket: any) => {
  selectedTicket.value = ticket
}

const closeQR = () => {
  selectedTicket.value = null
}

const downloadQR = async () => {
  if (!selectedTicket.value) return
  downloading.value = true
  try {
    const response = await fetch(selectedTicket.value.qrCodeUrl)
    const blob = await response.blob()
    const url = URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `qr-code-${selectedTicket.value.voucherCode}.png`
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    URL.revokeObjectURL(url)
  } catch {
    window.open(selectedTicket.value.qrCodeUrl, '_blank')
  } finally {
    downloading.value = false
  }
}

onMounted(() => {
  fetchTickets()
})
</script>
