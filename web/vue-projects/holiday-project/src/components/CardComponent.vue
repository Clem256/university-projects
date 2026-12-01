<script setup lang="ts">
import type { destinationModel } from '@/models/destinationModel.ts'
import { ref } from 'vue'
import {apiClient, useDestinationService} from "../services/DestinationService.ts"

const tabDestinations = ref<destinationModel[] | null>(null)
const destService = useDestinationService()
destService.getTabDestination().then((result)=>{
  tabDestinations.value = result
}).catch(console.error)
/* fetch("https://my-json-server.typicode.com/goncalve/plage/destinations")
  .then((response) => {
    if (response.ok) {
      return response.json();
    } else {
      throw 'Err' + response.status;
    }
  })
  .then((data) => {
    tabDestinations.value = data;
  })
  .catch((error) => {
    console.error(error);
  });
*/
//via axios

apiClient
  .get('/destinations')
  .then((response) => {
    tabDestinations.value = response.data
  })
  .catch((error) => console.log(error))
console.log(tabDestinations.value)
</script>

<template class="carte">
  <div v-if="tabDestinations">
    <div v-for="destination in tabDestinations" :key="destination.name" >

      <h2>{{ destination.name }}</h2>
      <router-link :to="{ name : 'destination' , params: {id : destination.id}}"><img :src="'../src/assets/images/'+destination.image" :alt="destination.name" /></router-link>
    </div>
  </div>
</template>
<style scoped>
.carte {
  padding: 0.3rem;
  margin: 0.3rem;
  text-align: center;
  border: 1px solid #39495c;
}

.carte img {
  max-width: 230px;
}
</style>
