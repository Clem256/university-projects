<script setup lang="ts">
import HelloWorld from './components/HelloWorld.vue'
import TheWelcome from './components/TheWelcome.vue'
import UnCompteur from "@/components/UnCompteur.vue";
import {onMounted, ref} from "vue";
const tabCompteur = ref([
  {id : "1" , style : false , debut : 5},
  {id : "2", style : true , debut: 0},
]);

let debut = ref(0);
let normal = ref(false);
let val = prompt("Style normal ou joli" , "normal")
/*if (val == "normal") {
  normal.value = false;
  debut.value = tabCompteur[0].debut;
}
else {
  normal.value = true;
  debut.value = tabCompteur[1].debut;
} */

function supprimerCompteur(id: string) {
  console.log(`Compteur ${id} à supprimer`);
  tabCompteur.value = tabCompteur.value.filter((item) => item.id !== id);

}

</script>

<template>
  <header>
    <img alt="Vue logo" class="logo" src="assets/logo.svg" width="125" height="125" />
    <div class="wrapper">
      <HelloWorld msg="You did it!" />
    </div>
  </header>

  <p>Bonjour à tous, c'est Fanta et Bob</p>

  <main>
    <UnCompteur
      v-for="compteur in tabCompteur"
      :key="compteur.id"
      :id="compteur.id"
      :debut="compteur.debut"
      :normal="compteur.style"
      @supprimer="supprimerCompteur(compteur.id)"
    />
    <TheWelcome />
  </main>
</template>

<style scoped>
header {
  line-height: 1.5;
}

.logo {
  display: block;
  margin: 0 auto 2rem;
}

@media (min-width: 1024px) {
  header {
    display: flex;
    place-items: center;
    padding-right: calc(var(--section-gap) / 2);
  }

  .logo {
    margin: 0 2rem 0 0;
  }

  header .wrapper {
    display: flex;
    place-items: flex-start;
    flex-wrap: wrap;
  }
}

.wrapper {
  background-color: red;
  color: white;
}
</style>
