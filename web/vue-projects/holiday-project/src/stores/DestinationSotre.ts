import {ref} from "vue";

const favorite = ref<string|null>(null)

function setFavorite (id : string) {
  favorite.value = id
}
export  function favoriteStore(){
  return {
    favorite,
    setFavorite
  }
}
