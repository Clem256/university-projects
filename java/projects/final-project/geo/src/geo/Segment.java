/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class Segment extends Figure{
    private double longeur;
    public Segment(double longeur){
        this.longeur = longeur;
    }

    public double getLongeur() {
        return longeur;
    }

    public void setLongeur(double longeur) {
        this.longeur = longeur;
    }
    public double Peri(double longeur){
        return longeur;
    }
    public double Surface(double longeur){
        return longeur;
    }
    @Override
    public boolean estSymetrique() {
        return true;
    }
    public String toString(){
        String txt = " ";
        txt = txt + " Longeur :" + this.longeur + ", Peri :" + this.Peri(longeur) + " , Surface :" + 
                this.Surface(longeur) + " , est symétrique :" + this.estSymetrique();
        return txt;
    }
}
