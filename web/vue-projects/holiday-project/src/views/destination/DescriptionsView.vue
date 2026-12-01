<script setup lang="ts">
import type {destinationModel} from "@/models/destinationModel.ts";

interface Props {
  dest : destinationModel
}
defineProps<Props>()
</script>

<template>
  <div class="descriptions">
    <p>{{ dest.description }}</p>
  </div>
</template>

<style scoped>

</style>
