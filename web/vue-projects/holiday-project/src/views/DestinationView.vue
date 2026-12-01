<script setup lang="ts">
import { useRoute } from 'vue-router'
const route  = useRoute();
import {useDestinationService} from "../services/DestinationService.ts"

import type { destinationModel } from '@/models/destinationModel.ts'
import {ref, watchEffect} from 'vue'

const destService = useDestinationService()
const tabDestinations = ref<destinationModel | null>(null); // prendre un objet et pas un tableau


watchEffect(() => {
  const id = route.params.id as string; // il doit etre à l'intérieur du watchEffect
  /* apiClient
    .get("/destinations/"+id)
    .then((response) => {
      tabDestinations.value = response.data
    })
    .catch((error) => console.log(error))})*/
  destService.getDestination(id).then((result)=>
    tabDestinations.value = result

  ).catch(console.error)})
</script>

<template>
  <div v-if="tabDestinations">
    <section class="destination-illustration">
      <h2>{{ tabDestinations.name }}</h2>
      <div class="destination-details">
        <img :src="'../src/assets/images/'+tabDestinations.image" :alt="tabDestinations.name" />
      </div>

    </section>
    <section  class="destination-information"> <!-- use v-for="" pour le numéro des expériences-->
        <nav>
          <ul>
            <li><RouterLink :to="{name : 'DestinationDescription'}">Descriptions</RouterLink></li>
            <li><RouterLink :to="{name : 'ExperienceDestination'}">Experiences</RouterLink></li>
          </ul>
        </nav>
          <RouterView :dest="tabDestinations"></RouterView>
    </section>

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
