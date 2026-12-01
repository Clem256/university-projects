/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package neige;

/**
 *
 * @author User
 */
public class Luge extends Materiel{
    private int nbPlace;

    public Luge(String reference , int nbPlace) {
        super(reference);
        this.nbPlace = nbPlace;
    }

    public int getNbPlace() {
        return nbPlace;
    }

    public void setNbPlace(int nbPlace) {
        this.nbPlace = nbPlace;
    }
        @Override
    public String toString(){
        return "Luge " + "\n" + " nbPlace :" + this.nbPlace + "\n"+ " Ref :" + this.getReference() + "\n" + "Dispo :" + this.isDispo();
    }

    @Override
    public double getPrixJournee() {
        if (nbPlace == 1){
            return 8;
        }
        else {
            return 12;
        }
    }
}
