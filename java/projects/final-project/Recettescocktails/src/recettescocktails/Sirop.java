/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

/**
 *
 * @author User
 */
public class Sirop extends IngredientLiquide{
    private double tauxSucre;

    public Sirop(String nom, Couleur couleur) {
        super(nom, couleur);
    }
    
    @Override
    public double getPrixUnitaire() {
        double res = 4;
        return res;
    }
}
