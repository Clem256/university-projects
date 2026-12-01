<script setup lang="ts">
import type {destinationModel} from "@/models/destinationModel.ts";

interface Props {
  dest : destinationModel
}
defineProps<Props>()
</script>

<template>
  <div class="container" v-for="(item, index) in dest.experiences" :key="index">
    <p>{{ item.name }}</p>
    <img :src="'/src/assets/images/'+item.image" :alt="item.name"/>
  </div>

</template>

<style scoped>

</style>
