/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

import static recettescocktails.Couleur.transparent;

/**
 *
 * @author User
 */
public class Alcool extends IngredientLiquide{
    private int degree;

    public Alcool(String nom, Couleur couleur,int degree) {
        super(nom, couleur);
        this.degree = degree;
    }


    

    public int getDegree() {
        return degree;
    }

    public void setDegree(int degree) {
        this.degree = degree;
    }
    public double getPrixUnitaire() {
        double res;
        Couleur coul = Couleur.transparent;
        if (coul == Couleur.transparent){
            res = (this.degree / 2)/100.0;
        }
        else {
            res = this.degree/100.0; //mettre en cL
        }
        return res;
    }
}
