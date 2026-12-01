/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */
public class Sphere extends Figure3D{
    private double rayon;
    public Sphere(double rayon){
        this.rayon = rayon;
    }
    public double calculVolume(){
        return 4.0 * Math.PI * rayon * rayon * rayon / 3.0 ;
    }
    public boolean estSymetrique(){
        return true;
    }
    public double calculSurface(){
        return 4.0 * Math.PI * rayon * rayon;
    }
    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }
   
}
