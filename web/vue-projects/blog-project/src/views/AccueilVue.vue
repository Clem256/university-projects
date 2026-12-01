<script setup lang="ts">
import {useArticleService} from "@/Service/ArticleService.ts";
import type {articleModel} from "@/models/articleModel.ts";
import {ref} from "vue";
const tabArticle = ref<string[]|null>(null)
const articleService =useArticleService()
const title = articleService.getAllArticles()
console.log(title)
title.then( res => { console.log(res) })
articleService.getAllArticles().then(articles => {
  tabArticle.value = articles;
})

</script>

<template>
<h1>Projet blog de Clément M</h1>
  <h2>Les articles du blog éphémère</h2>

  <p>{{ tabArticle}}</p>
  <div v-if="tabArticle">


  </div>
</template>

<style scoped>

</style>
