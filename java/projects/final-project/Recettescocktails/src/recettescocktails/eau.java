/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recettescocktails;

/**
 *
 * @author User
 */
public class eau extends IngredientLiquide {
    private String type;

    public eau(String nom, Couleur couleur, String type) {
        super(nom, couleur);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    @Override
    public double getPrixUnitaire() {
        double res;
        if (this.type == "plate"){
            res = 1;
        }
        else {
            res = 2;
        }
        return res;
    }
}
