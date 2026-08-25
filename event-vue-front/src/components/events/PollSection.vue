<template>
  <div class="mt-8" v-reveal>
    <div class="flex items-center gap-3 mb-6">
      <div class="w-10 h-10 rounded-xl bg-primary/10 flex items-center justify-center text-primary">
        <svg class="w-6 h-6" fill="none" stroke="currentColor" stroke-width="2.5" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
        </svg>
      </div>
      <h2 class="text-2xl font-extrabold text-on-primary tracking-tight italic">
        Sondage <span class="text-primary">Événement</span>
      </h2>
    </div>

    <div v-if="loading" class="flex justify-center py-10">
      <LoadingWave />
    </div>

    <div v-else-if="error" class="text-red-500 font-medium text-center py-10">
      {{ error }}
    </div>

    <template v-else-if="votes.length > 0">
      <div v-for="(vote, vIndex) in votes" :key="vote.trackingId" class="mb-12 last:mb-0">
        <p class="text-on-primary/50 font-medium text-lg mb-6 max-w-xl">
          {{ vote.question }}
        </p>

        <div class="grid gap-4 max-w-2xl">
          <button
            v-for="option in vote.options"
            :key="option.trackingId"
            @click="selectOption(vote.trackingId, option.trackingId)"
            :class="
              selectedVote === vote.trackingId && selectedOption === option.trackingId
                ? 'border-primary bg-primary/5 shadow-lg shadow-primary/5'
                : 'border-gray-100 bg-white hover:border-primary/30'
            "
            class="group flex items-center justify-between w-full rounded-[2rem] border-2 p-6 text-left transition-all duration-300"
          >
            <span
              :class="[
                'text-lg font-bold transition-colors',
                selectedVote === vote.trackingId && selectedOption === option.trackingId
                  ? 'text-primary' : 'text-on-primary/70',
              ]"
            >
              {{ option.name }}
            </span>
            <div
              :class="[
                'h-6 w-6 rounded-full border-2 flex items-center justify-center transition-all duration-300',
                selectedVote === vote.trackingId && selectedOption === option.trackingId
                  ? 'border-primary bg-primary' : 'border-gray-200',
              ]"
            >
              <div
                v-if="selectedVote === vote.trackingId && selectedOption === option.trackingId"
                class="h-2 w-2 rounded-full bg-white animate-pulse"
              ></div>
            </div>
          </button>
        </div>

        <div v-if="selectedVote === vote.trackingId" class="mt-6 max-w-2xl">
          <button
            @click="submitVote(vote.trackingId)"
            :disabled="submitting"
            class="group relative w-full overflow-hidden bg-on-primary text-white font-black py-6 rounded-3xl transition-all duration-300 hover:shadow-2xl active:scale-[0.98] flex items-center justify-center gap-4 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            <svg v-if="submitting" class="animate-spin h-5 w-5" viewBox="0 0 24 24">
              <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" fill="none" />
              <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" />
            </svg>
            <span class="relative z-10 uppercase tracking-[0.2em] text-xs">
              {{ submitting ? 'ENVOI...' : 'Enregistrer mon vote' }}
            </span>
            <div class="w-8 h-[2px] bg-primary group-hover:w-16 transition-all duration-500"></div>
            <div class="absolute inset-0 bg-primary opacity-0 group-hover:opacity-10 transition-opacity"></div>
          </button>
        </div>
      </div>
    </template>

    <div
      v-else
      class="text-center py-10 bg-white rounded-[3rem] border border-dashed border-gray-200"
    >
      <p class="text-on-primary/40 font-bold uppercase tracking-widest text-xs">
        Aucun sondage disponible pour cet événement
      </p>
    </div>

    <div
      v-if="successMessage"
      class="fixed top-6 left-1/2 -translate-x-1/2 z-[300] bg-green-500 text-white px-8 py-4 rounded-2xl shadow-2xl font-bold text-sm uppercase tracking-widest animate-rise"
    >
      {{ successMessage }}
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { voteService } from '@/services/vote.service'
import type { Vote } from '@/interfaces/vote'
import LoadingWave from '../LoadingWave.vue'

const props = defineProps<{
  event: any
}>()

const router = useRouter()
const authStore = useAuthStore()

const votes = ref<Vote[]>([])
const loading = ref(false)
const error = ref<string | null>(null)
const submitting = ref(false)
const selectedVote = ref<string | null>(null)
const selectedOption = ref<string | null>(null)
const successMessage = ref<string | null>(null)

let successTimer: ReturnType<typeof setTimeout> | null = null

const fetchVotes = async () => {
  if (!props.event?.uuid) return
  loading.value = true
  error.value = null
  try {
    votes.value = await voteService.getVotesForEvent(props.event.uuid)
  } catch (err) {
    error.value = 'Impossible de charger les sondages'
  } finally {
    loading.value = false
  }
}

const selectOption = (voteTrackingId: string, optionTrackingId: string) => {
  if (!authStore.isAuthenticated) {
    router.push('/login')
    return
  }
  selectedVote.value = voteTrackingId
  selectedOption.value = optionTrackingId
}

const submitVote = async (voteTrackingId: string) => {
  if (!selectedOption.value || !authStore.user) return
  submitting.value = true
  try {
    await voteService.submitVote({
      voteTrackingId,
      optionTrackingId: selectedOption.value,
      userTrackingId: authStore.user.trackingId,
    })
    selectedVote.value = null
    selectedOption.value = null
    successMessage.value = 'Votre vote a été enregistré avec succès !'
    if (successTimer) clearTimeout(successTimer)
    successTimer = setTimeout(() => {
      successMessage.value = null
    }, 4000)
  } catch (err: any) {
    const msg = err.response?.data?.message || "Erreur lors de l'envoi du vote"
    alert(msg)
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchVotes()
})
</script>
