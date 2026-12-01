<script setup lang="ts">
import type { CourseModel } from "@/models/CourseModel.ts";
import { ref } from "vue";

const listec = ref<CourseModel[]>([
  { id: 1, nom: "salade", importance: false },
  { id: 2, nom: "noix", importance: true },
  { id: 3, nom: "radis", importance: false },
]);

const nouvelleArticle = ref('');
const urgence = ref(false);
const id = ref(0);

function add_element() {
  id.value += 1;
  listec.value.push({ id: id.value, nom: nouvelleArticle.value, importance: urgence.value });
}

function delete_element(id: number) {
  listec.value.splice(id, 1);
}

function delete_all_element() {
  listec.value = [];
}
function modifCourse(id: number, nom: string, importance: boolean) {
  listec.value[id].nom = nom;
  listec.value[id].importance = importance;
}

function annulerElement(item: CourseModel) {
  const modify_elementDiv = document.getElementById(`modify_${item.id}`);
  if (modify_elementDiv) modify_elementDiv.classList.toggle("hidden");
}
</script>


<template>
  <div class="container">
    <div class="ajout">
      <h2>Ajouter un article</h2>
      <div class="form" @submit.prevent="add_element">
        <h4>Ajouter un article</h4>
        <input v-model="nouvelleArticle" required />
        <input v-model="urgence" type="checkbox" /> Urgent
        <h5>
          Vous souhaitez ajouter {{ nouvelleArticle }}
          <strong v-if="urgence"> et c'est urgent </strong>
        </h5>
        <button class="button" v-on:click="add_element">Ajouter</button>
      </div>
    </div>

    <div class="gestionnaire">
      <h2>Liste de mes courses</h2>
      <ul>
        <li v-for="(item, index) in listec" :key="item.id">
          <span v-if="item.importance" style="background-color: yellow" class="nom">
            {{ item.nom }} (urgent)
          </span>
          <span v-else class="nom">{{ item.nom }}</span>

          <div class="baseButton">
            <button @click="annulerElement(item)">Modifier</button>
            <button @click="delete_element(index)">Supprimer</button>
          </div>

          <!-- Section pour la modification -->
          <div class="modify_element" :id="`modify_${item.id}`" >
            <input v-model="item.nom" type="text" placeholder="Valeur..." />
            <input v-model="item.importance" type="checkbox" /> Urgent
            <button @click="modifCourse(index, item.nom, item.importance)">Sauvegarder</button>
            <button @click="annulerElement(item)">Annuler</button>
            <button @click="delete_element(index)">Supprimer</button>
          </div>
        </li>
      </ul>
      <button @click="delete_all_element()">Supprimer tous les éléments</button>
    </div>
  </div>
</template>


<style scoped>
.hidden {
  display: none;
}
.block {
  display: block;
}
  .container {
    width: 100%;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    flex-wrap: wrap;
    max-width: 800px;
  }
  .ajout {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    width: 100%;
  }
</style>
