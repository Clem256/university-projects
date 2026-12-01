/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */
public class Triangle {
    private double cote1;
    private double cote2;
    private double cote3;
    public Triangle(double cote1 , double cote2 , double cote3){
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.cote3 = cote3;
    }
    public Triangle(double cote1 , double cote2){
        this.cote1 = cote1;
        this.cote2 = cote2;
    }
    public double calcPeri(){
        return cote1 + cote2 + cote3;
    }
    public double calcSurface(){
        return (cote1 + cote2) / 2;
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
