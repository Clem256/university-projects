/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class Cercle extends Figure2d{
    private double rayon;
    public Cercle(double rayon){
        this.rayon = rayon;
    }
    public double Peri(double rayon){
        return 2*Math.PI * rayon;
    }

    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }
    public double Surface(double rayon){
        return rayon * rayon * Math.PI;
    }
    @Override
    public boolean estSymetrique() {
        return true;
    }
    public String toString(){
        String txt = "";
        txt = txt + " Rayon :" + this.rayon + ", Perimètre :" + this.Peri(rayon) + ", Surface :" 
                + this.Surface(rayon) + " , est symetrique :" + this.estSymetrique();
        return txt;
        
    }
}
