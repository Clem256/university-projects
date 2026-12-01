<script setup lang="ts"></script>
<template>
  <p>le <em>template</em> de NavComponent</p>
</template>
<style scoped>
nav {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  margin-top: 0;
  padding: 30px;
  background: #2c3e50;
  color: white;
  display: flex;
  align-items: center;
  border-bottom: 5px solid #4e6c71;
  z-index: 2;
}

nav a {
  display: inline-block;
  margin-right: 20px;
  color: white;
  opacity: 0.7;
  text-decoration: none;
  font-weight: bold;
}

/* complétez la règle ici pour que ce soit
le style également du lien vers la route
courante */
nav a:hover {
  opacity: 1;
}
</style>
