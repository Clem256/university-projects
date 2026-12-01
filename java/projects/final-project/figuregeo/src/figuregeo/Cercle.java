/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */
public class Cercle {
    private double rayon;
    public Cercle(double rayon){
        this.rayon = rayon;
    }
    public double periCercle(){
        return 2 * Math.PI * rayon;
    }
    public double volCercle(){
        return Math.PI * rayon * rayon;
    }
    public boolean estSymetrique(){
        return true;
    } 
    
    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }
}
