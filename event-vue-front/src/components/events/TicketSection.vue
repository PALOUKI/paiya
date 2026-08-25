<template>
  <div class="mt-8" v-reveal>
    <div class="flex items-center gap-3 mb-6">
      <div
        class="w-10 h-10 rounded-xl bg-primary/10 flex items-center justify-center text-primary"
      >
        <svg
          class="w-6 h-6"
          fill="none"
          stroke="currentColor"
          stroke-width="2.5"
          viewBox="0 0 24 24"
        >
          <path
            stroke-linecap="round"
            stroke-linejoin="round"
            d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"
          />
        </svg>
      </div>
      <h2 class="text-2xl font-extrabold text-on-primary tracking-tight italic">
        Billets <span class="text-primary">Disponibles</span>
      </h2>
    </div>

    <div v-if="loading" class="flex justify-center py-10">
      <LoadingWave />
    </div>

    <div v-else-if="error" class="text-red-500 font-medium text-center py-10">
      {{ error }}
    </div>

    <div
      v-else-if="tickets.length > 0"
      class="grid gap-6 md:grid-cols-2 lg:grid-cols-3"
    >
      <div
        v-for="ticket in tickets"
        :key="ticket.trackingId"
        class="relative overflow-hidden rounded-[2rem] border-2 border-gray-100 bg-white p-4 sm:p-6 transition-all duration-300 hover:shadow-xl hover:border-primary/30"
      >
        <div class="flex items-center justify-between gap-3 mb-4">
          <span
            class="flex-shrink-0 px-4 py-1.5 rounded-full bg-primary/10 text-primary text-xs font-black uppercase tracking-widest"
          >
            {{ ticket.type }}
          </span>
          <span class="text-xs font-bold text-on-primary/40 whitespace-nowrap">
            {{ ticket.nombreTicketRestant }} restant(s)
          </span>
        </div>

        <div class="mb-6 flex items-baseline gap-1 whitespace-nowrap">
          <span class="text-4xl font-black text-on-primary">{{
            ticket.price.toLocaleString()
          }}</span>
          <span class="text-on-primary/40 font-bold">FCFA</span>
        </div>

        <div class="space-y-2 mb-6 text-sm">
          <div class="flex justify-between">
            <span class="text-on-primary/50">Disponibles</span>
            <span class="font-bold">{{ ticket.nombreTicketDisponible }}</span>
          </div>
          <div class="flex justify-between">
            <span class="text-on-primary/50">Vendus</span>
            <span class="font-bold">{{ ticket.nombreTicketVendu }}</span>
          </div>
        </div>

        <button
          @click="handleBuy(ticket)"
          :disabled="!ticket.isAvailable || ticket.nombreTicketRestant <= 0"
          class="group relative w-full px-8 py-3 text-[11px] font-bold uppercase tracking-widest border-2 rounded-full overflow-hidden transition-all duration-300 disabled:opacity-40 disabled:cursor-not-allowed"
          :class="
            ticket.isAvailable && ticket.nombreTicketRestant > 0
              ? 'text-primary border-primary'
              : 'text-gray-300 border-gray-200'
          "
        >
          <span class="relative z-10 group-hover:text-white transition-colors duration-300">
            {{
              ticket.isAvailable && ticket.nombreTicketRestant > 0
                ? 'ACHETER'
                : 'INDISPONIBLE'
            }}
          </span>
          <div
            v-if="ticket.isAvailable && ticket.nombreTicketRestant > 0"
            class="absolute inset-0 bg-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"
          ></div>
        </button>
      </div>
    </div>

    <div
      v-else
      class="text-center py-10 bg-white rounded-[3rem] border border-dashed border-gray-200"
    >
      <p
        class="text-on-primary/40 font-bold uppercase tracking-widest text-xs"
      >
        Aucun billet disponible pour cet événement
      </p>
    </div>

    <!-- Success Notification -->
    <div
      v-if="successMessage"
      class="fixed top-6 left-1/2 -translate-x-1/2 z-[300] bg-green-500 text-white px-8 py-4 rounded-2xl shadow-2xl font-bold text-sm uppercase tracking-widest animate-rise"
    >
      {{ successMessage }}
    </div>

    <!-- Purchase Modal -->
    <Teleport to="body">
      <div
        v-if="showPurchaseModal"
        class="fixed inset-0 z-[200] flex items-center justify-center p-6"
      >
        <div
          class="absolute inset-0 bg-black/40 backdrop-blur-sm"
          @click="closePurchaseModal"
        ></div>
        <div
          class="relative bg-white rounded-[2rem] p-8 max-w-md w-full shadow-2xl animate-rise"
        >
          <div
            class="w-14 h-14 rounded-2xl bg-primary/10 flex items-center justify-center text-primary mx-auto mb-4"
          >
            <svg
              class="w-7 h-7"
              fill="none"
              stroke="currentColor"
              stroke-width="2.5"
              viewBox="0 0 24 24"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 00-2 2v3a2 2 0 110 4v3a2 2 0 002 2h14a2 2 0 002-2v-3a2 2 0 110-4V7a2 2 0 00-2-2H5z"
              />
            </svg>
          </div>
          <h3 class="text-2xl font-black text-on-primary text-center mb-2">
            Acheter des billets
          </h3>
          <p class="text-on-primary/50 font-medium text-center mb-8">
            {{ selectedTicket?.type }} &mdash;
            <span class="whitespace-nowrap">{{ selectedTicket?.price.toLocaleString() }} FCFA</span> / unité
          </p>

          <div class="flex items-center justify-center gap-6 mb-8">
            <button
              @click="decrementQuantity"
              class="w-12 h-12 rounded-xl bg-gray-100 hover:bg-gray-200 font-black text-lg transition-all active:scale-95"
            >
              -
            </button>
            <span
              class="text-4xl font-black text-on-primary w-14 text-center"
              >{{ purchaseQuantity }}</span
            >
            <button
              @click="incrementQuantity"
              class="w-12 h-12 rounded-xl bg-gray-100 hover:bg-gray-200 font-black text-lg transition-all active:scale-95"
            >
              +
            </button>
          </div>

          <div
            class="bg-gray-50 rounded-2xl p-5 mb-8 flex justify-between items-center"
          >
            <span class="font-bold text-on-primary">Total</span>
            <span class="text-2xl font-black text-primary whitespace-nowrap"
              >{{
                (
                  (selectedTicket?.price || 0) * purchaseQuantity
                ).toLocaleString()
              }}
              FCFA</span
            >
          </div>

          <div class="flex gap-3">
            <button
              @click="closePurchaseModal"
              class="group relative flex-1 px-8 py-3 text-[11px] font-bold uppercase tracking-widest border-2 border-on-primary text-on-primary rounded-full overflow-hidden transition-all duration-300"
            >
              <span class="relative z-10 group-hover:text-white transition-colors duration-300">ANNULER</span>
              <div class="absolute inset-0 bg-on-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"></div>
            </button>
            <button
              @click="confirmPurchase"
              :disabled="purchasing"
              class="group relative flex-1 px-8 py-3 text-[11px] font-bold uppercase tracking-widest border-2 border-on-primary text-on-primary rounded-full overflow-hidden transition-all duration-300 disabled:opacity-40 disabled:cursor-not-allowed"
            >
              <span class="relative z-10 group-hover:text-white transition-colors duration-300">
                {{ purchasing ? 'ACHAT...' : 'CONFIRMER' }}
              </span>
              <div class="absolute inset-0 bg-on-primary transform -translate-x-full group-hover:translate-x-0 transition-transform duration-500 ease-out"></div>
            </button>
          </div>
        </div>
      </div>
    </Teleport>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { ticketService } from '@/services/ticket.service'
import type { Ticket } from '@/interfaces/ticket'
import LoadingWave from '../LoadingWave.vue'

const props = defineProps<{
  eventTrackingId: string
}>()

const router = useRouter()
const authStore = useAuthStore()

const tickets = ref<Ticket[]>([])
const loading = ref(false)
const error = ref<string | null>(null)

const selectedTicket = ref<Ticket | null>(null)
const showPurchaseModal = ref(false)
const purchaseQuantity = ref(1)
const purchasing = ref(false)
const successMessage = ref<string | null>(null)

let successTimer: ReturnType<typeof setTimeout> | null = null

const fetchTickets = async () => {
  loading.value = true
  error.value = null
  try {
    tickets.value = await ticketService.getTemplateForEvent(
      props.eventTrackingId,
    )
  } catch (err) {
    error.value = 'Impossible de charger les billets'
  } finally {
    loading.value = false
  }
}

const handleBuy = (ticket: Ticket) => {
  if (!authStore.isAuthenticated) {
    router.push('/login')
    return
  }
  selectedTicket.value = ticket
  purchaseQuantity.value = 1
  showPurchaseModal.value = true
}

const closePurchaseModal = () => {
  showPurchaseModal.value = false
  selectedTicket.value = null
}

const decrementQuantity = () => {
  if (purchaseQuantity.value > 1) purchaseQuantity.value--
}

const incrementQuantity = () => {
  const max = selectedTicket.value?.nombreTicketRestant || 1
  if (purchaseQuantity.value < max) purchaseQuantity.value++
}

const confirmPurchase = async () => {
  if (!selectedTicket.value || !authStore.user) return
  purchasing.value = true
  try {
    const result = await ticketService.purchaseTicket({
      buyerId: authStore.user.trackingId,
      templateTrackingId: selectedTicket.value.trackingId,
      nombreTicketAchete: purchaseQuantity.value,
    })
    closePurchaseModal()

    successMessage.value = `Achat réussi ! ${result.length} billet(s) acheté(s).`
    if (successTimer) clearTimeout(successTimer)
    successTimer = setTimeout(() => {
      successMessage.value = null
    }, 4000)

    await fetchTickets()
  } catch (err: any) {
    const msg =
      err.response?.data?.message ||
      "Erreur lors de l'achat. Veuillez réessayer."
    alert(msg)
  } finally {
    purchasing.value = false
  }
}

onMounted(() => {
  fetchTickets()
})
</script>
