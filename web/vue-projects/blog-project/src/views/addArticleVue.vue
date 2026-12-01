<script setup lang="ts">
import {ref} from "vue";
</script>

<template>
<h1>Blog de CLément M</h1>
  <h2>Ajouter un article</h2>
  <p>Titre</p>
  <input type="text" placeholder="Titre" />
  <p>contenu</p>
  <input type="text" placeholder="Contenu"/>
  <RouterLink :to="{ name : 'home'}">Retour</RouterLink>
  <input type="button" value="Ajouter" class="btn" />
</template>

<style scoped>

</style>
