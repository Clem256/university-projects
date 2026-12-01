/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package neige;

/**
 *
 * @author User
 */
public class Chaussure extends Materiel{
    private int pointure;
    public Chaussure(String reference , int pointure) {
        super(reference);
        this.pointure = pointure;
    }

    public int getPointure() {
        return pointure;
    }

    public void setPointure(int pointure) {
        this.pointure = pointure;
    }
    @Override
    public String toString(){
        return "Chaussure " + "\n" + " Pointure :" + this.pointure + "\n"+ " Ref :" + this.getReference() + "\n" + "Dispo :" + this.isDispo();
    }

    @Override
    public double getPrixJournee() {
        return 12;
    }
}
