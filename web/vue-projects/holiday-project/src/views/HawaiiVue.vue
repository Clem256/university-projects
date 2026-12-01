<script setup lang="ts">
import axios, { type AxiosInstance } from 'axios'
import type { destinationModel } from '@/models/destinationModel.ts'
import { ref } from 'vue'
const tabDestinations = ref<destinationModel | null>(null); // prendre un objet et pas un tableau
const apiClient: AxiosInstance = axios.create({
  baseURL: 'https://my-json-server.typicode.com/goncalve/plage/destinations',
  headers: { Accept: 'application/json' },
})
apiClient
  .get("/3")
  .then((response) => {
    tabDestinations.value = response.data
  })
  .catch((error) => console.log(error))
</script>

<template>
  <div v-if="tabDestinations">
    <h2>{{ tabDestinations.name }}</h2>
    <div class="destination-details">
      <img :src="'../src/assets/images/'+tabDestinations.image" :alt="tabDestinations.name" />
      <p>{{ tabDestinations.description }}</p>
    </div>

  </div>
</template>


<style scoped>
.destination-details {
  display: flex;
  gap: 30px;
  align-items: center;
}

.destination-details img {
  border-radius: 4px;
  border: 3px solid white;
  box-shadow: 0 0 10px 0 rgba(0, 0, 0, 0.2);
}
</style>
