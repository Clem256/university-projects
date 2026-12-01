import type { destinationModel } from "@/models/destinationModel";

import axios, { type AxiosInstance } from 'axios'

export const apiClient: AxiosInstance = axios.create({
  baseURL: 'https://my-json-server.typicode.com/goncalve/plage',
  headers: { Accept: 'application/json' },
})

//voir les méthode du cours
async function getTabDestination() : Promise<destinationModel[]> {
  return apiClient
    .get('/destinations')
    .then(response => {
      return response.data
    })
}

async function getDestination(id : string) : Promise<destinationModel> {
  return apiClient
    .get(`/destinations/${id}`)
    .then(response => {
      return response.data
    })
}
export function useDestinationService(){
  return {getTabDestination , getDestination}
}

