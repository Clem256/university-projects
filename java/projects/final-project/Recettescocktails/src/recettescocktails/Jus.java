/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

/**
 *
 * @author User
 */
public class Jus extends IngredientLiquide{
    private String NomFruits;

    public Jus(String nom, Couleur couleur) {
        super(nom, couleur);
    }


    public String getNomFruits() {
        return NomFruits;
    }

    public void setNomFruits(String NomFruits) {
        this.NomFruits = NomFruits;
    }
    @Override
    public double getPrixUnitaire() {
        double res = 4;
        return res;
    }
}
