<script setup lang="ts">
import { favoriteStore} from "@/stores/DestinationSotre.ts";
import {useDestinationService} from "../services/DestinationService.ts"
import type {destinationModel} from "@/models/destinationModel.ts";
import {ref, watchEffect} from "vue";
import {useRoute} from "vue-router";
const store = favoriteStore()
const route  = useRoute();

const favorite = store.favorite
const tabDestination = ref<destinationModel|null>(null)

const destService = useDestinationService()
watchEffect(() => {
  const id = route.params.id as string;
  destService.getDestination(id).then((result)=>
    tabDestination.value = result
  ).catch(console.error)})
</script>

<template>
  <fieldset>

  </fieldset>
</template>

<style scoped>

</style>
