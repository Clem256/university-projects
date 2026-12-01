<script setup lang="ts">
import {ref} from "vue";

const props = defineProps<{
  texte : string,
}>()
const text : string = props.texte
</script>

<template>
{{ text}}
</template>

<style scoped>

</style>
