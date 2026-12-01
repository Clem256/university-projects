<script setup lang="ts">
import { ref, watch } from "vue";
import UneLigne from "@/components/UneLigne.vue";

const props = defineProps<{
  texte: string,
  repetition: string
}>()

const text = ref<string>(props.texte)
const repetition2 = ref<string>(props.repetition)

watch(() => props.texte, (newVal) => text.value = newVal)
watch(() => props.repetition, (newVal) => repetition2.value = newVal)
</script>

<template>
  <div>
    <p v-for="n in repetition2" :key="n">
      <UneLigne :texte="text">
      </UneLigne></p>
  </div>
</template>

<style scoped>
</style>
