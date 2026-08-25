import type { Category } from './category'

export interface Event {
  startDateTime: string
  endDateTime: string
  images: string[]
  uuid: string
  name: string
  description: string
  capacity: number
  city: string | null
  latitude: string | null
  longitude: string | null
  category: Category | null
  isFavorite: boolean
  organizerId: string
  organizerName: string
  organizerEmail: string
}
