/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class Sphere extends Figure3d {

    private double rayon;

    public Sphere(double rayon) {
        this.rayon = rayon;
    }

    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }
    public double Surface(double rayon) {
        return 4 * Math.PI * rayon * rayon;
    }

    public double Volume(double rayon) {
        return 4 / (3 * Math.PI * rayon * rayon * rayon);
    }

    @Override
    public boolean estSymetrique() {
        return true;
    }

    public String toString() {
        String txt = "";
        txt = txt + " Rayon :" + this.rayon +  ", Surface :"
                + this.Surface(rayon) + ", Volume " + this.Volume(rayon) + " , est symetrique :" + this.estSymetrique();
        return txt;
    }
}
