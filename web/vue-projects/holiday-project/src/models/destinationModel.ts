import type { experienceModel } from '@/models/experienceModel.ts'

export interface destinationModel {
  name: string
  slug: string
  image: string
  id : string
  description: string
  experiences: experienceModel[]
}
