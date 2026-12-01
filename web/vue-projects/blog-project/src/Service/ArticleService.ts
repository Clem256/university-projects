import axios, { type AxiosInstance } from 'axios'
import type {articleModel} from "@/models/articleModel.ts";
export const apiClient : AxiosInstance = axios.create({
  baseURL : 'https://liris-ktbs01.insa-lyon.fr:8000',
  headers : { Accept: 'application/json' },
})

async function getAllArticles() : Promise<string[]> {
  return apiClient
    .get('/blogephem')
    .then(res => {
      return (res.data as string[]).map((x: string) => x.replace(/..*\//,''))
    })
}
async function getArticleByName(name: String){
  return apiClient
    .get('blogephem/'+name)
    .then(res => {
      return res.data
    })
}

export function useArticleService(){
  return {getAllArticles , getArticleByName ,}
}
