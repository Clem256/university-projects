/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package neige;

/**
 *
 * @author User
 */
public class Ski extends Materiel{
    private int longeur;
    private String marque;
    public Ski(String marque, int longeur, String reference){
        super(reference);
        this.longeur = longeur;
        this.marque = marque;
    }

    public int getLongeur() {
        return longeur;
    }

    public void setLongeur(int longeur) {
        this.longeur = longeur;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }
    @Override
    public String toString(){
        return "Skis " + "\n" + " Marque :" + this.marque + "\n" + "Longeur : " + this.longeur + "\n" 
                +  " Ref :" + this.getReference() + "\n" + "Dispo :" + this.isDispo();
    }

    @Override
    public double getPrixJournee() {
        if (this.marque == "Rossignol"){
            return 20;
        }
        else if(this.marque == "Atomic"){
            return 18;
        }
        else {
            return 14;
        }
    }
}
