/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */
public class Parralepipede extends Figure3D{
    private double cote1;
    private double cote2;
    private double cote3;
    public Parralepipede (double cote1,double cote2,double cote3){
        this.cote1 = cote1; // largeur 
        this.cote2 = cote2; // longeur
        this.cote3 = cote3;
    }
    public Parralepipede(double cote1,double cote2){
        this.cote1 = cote1; // largeur 
        this.cote2 = cote2; // longeur
    }
    public double CalcParralepipede(){
        return 2*(cote1 + cote2);
    }
    public double CalcSurf(){
        return 2 * cote1 * cote2 + 2*cote1 * cote3 + 2*cote2*cote3;
    }
    public double CalcVolume(){
        return cote1 * cote2 * cote3;
    }
    public boolean estSymetrique(){
        return true;
    }
    public double getCote1() {
        return cote1;
    }

    public void setCote1(double cote1) {
        this.cote1 = cote1;
    }

    public double getCote2() {
        return cote2;
    }

    public void setCote2(double cote2) {
        this.cote2 = cote2;
    }

    public double getCote3() {
        return cote3;
    }

    public void setCote3(double cote3) {
        this.cote3 = cote3;
    }
}
