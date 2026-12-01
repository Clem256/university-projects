/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */
public class Segment {

    
    private double longeur;
    public Segment(double longeur){
        this.longeur = longeur;
    }
    public double calculerPeri(){
        return longeur;
    }
    public boolean estSymetrique(){
        return true;
    }
    public double getLongeur() {
        return longeur;
    }

    public void setLongeur(double longeur) {
        this.longeur = longeur;
    }
}
