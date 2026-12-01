/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class PPD extends Figure3d {

    private double cote1;
    private double cote2;
    private double cote3;

    public PPD(double cote1, double cote2, double cote3) {
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.cote3 = cote3;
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


    public double Surface(double cote1, double cote2, double cote3) {
        return 2 * (cote1 * cote2 + cote1 * cote3 + cote2 * cote3);
    }

    public double Volume(double cote1, double cote2, double cote3) {
        return cote1 * cote2 * cote3;
    }

    @Override
    public boolean estSymetrique() {
        return true;
    }

    public String toString() {
        String txt = " ";
        txt = txt + " cote1 :" + this.cote1 + " cote2 :" + this.cote2 + " cote3 :" + this.cote3
                + " , Surface :"
                + this.Surface(cote1, cote2, cote3) + " , est symétrique :" + this.estSymetrique();
        return txt;
    }

}
