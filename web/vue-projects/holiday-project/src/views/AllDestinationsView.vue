<template>
  <h1>All destinations</h1>
  <div class="container">
    <card-component />
  </div>
</template>
<style scoped>
img {
  max-width: 230px;
}

.container{
  display: flex;
  justify-content: space-between;
}
</style>
<script setup lang="ts">
import CardComponent from '@/components/CardComponent.vue'
</script>
