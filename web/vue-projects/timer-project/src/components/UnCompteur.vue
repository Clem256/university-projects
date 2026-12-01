<script setup lang="ts">
import {computed, onMounted, ref} from 'vue';

// import type {CompteurModel} from
//let c = ref(0);
const props = defineProps<{
  id : number;
  debut: number;
  normal : boolean;
}>();
/*interface Props {
  compteur = comp
} */
let c = ref(props.debut);
let style = ref(props.normal);
const goodC = computed(() => {
  const s = c.value % 60;
  const m = Math.floor(c.value / 60);
  return `${m} minutes et ${s} secondes`;
});

const emit = defineEmits<{
  'supprimer':[id : string]
}>()

const boutondesactive = ref(true);
setTimeout(() => boutondesactive.value = false, 6000);

setInterval(() => {
  c.value += 1;
  console.log(c.value);
}, 1000);
const texteBoutonClique = ref<string|null>(""); //important sinon erreur string | null
function listener(event: Event): void {
  const element = event.target as HTMLElement; // important
  if (element.tagName == 'BUTTON'){
    texteBoutonClique.value = element.textContent;
  }
}
function listenSupprimer(): void {
  emit('supprimer' , c.id) ;
  console.log("suppression");
}
onMounted(() => {
  clearInterval(c.value);
  clearTimeout(boutondesactive.value);
});
</script>

<template>
  <div class="c" @click="listener">
    <p v-show="c <= 5">bienvenue (v-show)</p>
    <p v-if="c <= 5"> bienvenue (v-if)</p>
    <p v-else-if="c <= 10">Le temps passe ...</p>
    <p v-else>Encore le temps qui passe trop vite...</p>
    <p>{{goodC}}</p>
    <button v-bind:disabled="boutondesactive" class="button">6s</button>
    <button v-on:click="c = 0" class="button" >restart</button>
    <p v-if="style == false">Temps écoulé : {{c}} secondes</p>
    <p v-else-if="c <= 10">Le temps passe vite en vacance...</p>

    <p>Clic sur {{ texteBoutonClique }}</p>
    <button @click="listenSupprimer">Suprimer</button>
  </div>
</template>

<style scoped>
p {
  color: green;
  background-color: white;
}
</style>
