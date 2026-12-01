/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

/**
 *
 * @author User
 */
public class IngrediantSolide extends Ingredient{

    public IngrediantSolide(String nom, Couleur couleur, Unite unite) {
        super(nom, couleur, unite);
    }
    @Override
    public double getPrixUnitaire() {
        return 0.5;
    }
    
}
