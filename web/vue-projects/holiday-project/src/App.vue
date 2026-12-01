<script setup lang="ts"></script>

<template>
  <header>
    <!-- <NavComponent/> -->
    <router-link :to="{ name: 'AllDestinations' ,params : {slug : 'home'}}">All destination</router-link>
    <router-link :to="{ name: 'about' }">About</router-link>
    <router-link :to="{ name : 'destination' , params: {id : 3}}">Hawaii mon favori</router-link>
    <router-link :to="{name : 'preference'}">Preference</router-link>
  </header>
  <router-view />
</template>
