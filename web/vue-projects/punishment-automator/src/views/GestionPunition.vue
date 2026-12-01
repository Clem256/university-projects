<script setup lang="ts">

import {ref} from "vue";
import EcritLigne from "@/views/EcritLigne.vue";

const ligne = ref<string>("")
const repetition = ref<string>("")
  let entete  = ref("La punition est en cours d'écriture")
if (ligne.value !== ""){
  setInterval(function ()
    {  entete.value = "La punition est finit"},
    5000
  );
}


</script>

<template>
  {{ entete }}
<fieldset>
  <legend>Quelle est la ligne et combien de fois</legend>
  Ligne : <input type="text" v-model="ligne"/>
  <input type="number" v-model.number="repetition" />
  {{ ligne}}
  {{ repetition }}
</fieldset>
    <EcritLigne :texte="ligne" :repetition="repetition"></EcritLigne>
</template>

<style scoped>

</style>
