/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

/**
 *
 * @author User
 */
public abstract class Ingredient {
    private String nom;
    private Couleur couleur;
    private Unite unite;
    public Ingredient(String nom , Couleur couleur , Unite unite){
        this.nom = nom;
        this.couleur = couleur;
        this.unite = unite;
    }
    public  abstract double  getPrixUnitaire();
    public String getNom(){
        
        return null;
        
    } 

    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }

    public Unite getUnite() {
        return unite;
    }

    public void setUnite(Unite unite) {
        this.unite = unite;
    }
}
