/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class Carree extends Rectangle{
    
    public Carree(double longeur, double largeur) {
        super(longeur, largeur);
    }
    public double Peri(double longeur){
        return 4*longeur;
    }
    public double Surface(double longeur,double largeur){
        return longeur*largeur;
    }
    public boolean estSymetrique(){
        return true;
    }
    public String toString(double longeur,double largeur){
        String txt = "";
        txt = txt + " largeur :" + this.getLargeur() + ",longeur :" + this.getLongeur() + " , Peri :" + this.Peri(longeur) + " , Surface : " 
                + this.Surface(longeur, largeur) + " , est Symetrique : " + estSymetrique();
        return txt;
    }
}
