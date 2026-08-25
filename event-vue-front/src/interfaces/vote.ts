export interface VoteOption {
  trackingId: string
  name: string
}

export interface Vote {
  trackingId: string
  question: string
  options: VoteOption[]
  statusVote: boolean
  eventTrackingId: string
  creatorId: string
}

export interface VoteSubmission {
  voteTrackingId: string
  optionTrackingId: string
  userTrackingId: string
}
