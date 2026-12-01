/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */
public class carree extends Rectangle{
    public carree(double longeur, double larg) {
        super(longeur, larg);
    }
    public double calculePerimetre(double longeur, double larg){
        return 2 * (longeur * larg);
    }
    
    public boolean estSymetrique(){
        return true;
    }
    public double calculSurface(){
        return longeur * larg;
    }
    public double getLongeur() {
        return longeur;
    }

    public void setLongeur(double longeur) {
        this.longeur = longeur;
    }

    public double getLarg() {
        return larg;
    }

    public void setLarg(double larg) {
        this.larg = larg;
    }

}
