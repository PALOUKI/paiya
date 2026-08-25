import { publicApi, apiClient } from './api'
import type { Vote, VoteSubmission } from '@/interfaces/vote'

interface PaginatedResponse<T> {
  content: T[]
  totalPages: number
  totalElements: number
}

export const voteService = {
  async getVotesForEvent(eventTrackingId: string): Promise<Vote[]> {
    const response = await publicApi.get<PaginatedResponse<Vote>>(
      `/votes/allForOneEvent/${eventTrackingId}`,
    )
    return response.data.content
  },

  async submitVote(submission: VoteSubmission): Promise<void> {
    await apiClient.post(`/votes/${submission.voteTrackingId}/vote`, {
      optionTrackingId: submission.optionTrackingId,
      userTrackingId: submission.userTrackingId,
    })
  },
}
