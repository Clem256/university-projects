/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

import java.util.HashMap;
import java.util.Set;

/**
 *
 * @author User
 */
public class Cocktails {
    private String nom;
    private Boolean alcoolise;
    HashMap<Ingredient, Integer>  mapRecette = new HashMap<Ingredient, Integer>();
     public Cocktails(String Nom ,HashMap<Ingredient, Integer>  recette ){
         this.nom = nom;
         this.mapRecette = recette;
     }
     public double getPrixRevient(){
        return 0;
     }
    public double getPrixVente(){
        return 0;
     }
    public String getNomCocktails(){
        return null;
    }
    public boolean estAlcoolise(){
        
        return false;
    }
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Boolean getAlcoolise() {
        return alcoolise;
    }

    public void setAlcoolise(Boolean alcoolise) {
        this.alcoolise = alcoolise;
    }

    public HashMap<Ingredient, Integer> getMapRecette() {
        return mapRecette;
    }

    public void setMapRecette(HashMap<Ingredient, Integer> mapRecette) {
        this.mapRecette = mapRecette;
    }
//    public void initAlcoolise(){
//        alcoolise = false;
//        for (Ingredient ingredient : ingredients){
//            if (ingredient instanceof Alcool){
//                alcoolise = true;
//                return;
//            }
//        }
//    }

    private static class mapIngredient {

        public mapIngredient() {
        }
    }
}
