/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class Rectangle extends Figure2d{
    private double longeur;
    private double largeur;
    public Rectangle(double longeur , double largeur){
        this.longeur = longeur;
        this.largeur = largeur;
    }

    public double getLongeur() {
        return longeur;
    }

    public void setLongeur(double longeur) {
        this.longeur = longeur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }
    public double Peri(double longeur , double largeur){
        return 2*(longeur * largeur);
    }
    public double Surface(double longeur,double largeur){
        return longeur * largeur;
    }
    @Override
    public boolean estSymetrique() {
        return true;
    }
    public String toString(){
        String txt = "";
        txt = txt + " largeur :" + this.largeur + ",longeur :" + this.longeur + " , Perimetre :" + this.Peri(longeur, largeur)
               + " , Surface :" + this.Surface(longeur, largeur) + " , est symétrique :" + this.estSymetrique();
        return txt;
    }
}
