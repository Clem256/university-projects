/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package entrainement;

/**
 *
 * @author User
 */
public class Entrainement {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        test t = new test(10, (float) 10.0);
        t2 t1 = new t2(10,(float)10.0,20);
        System.out.println(t1.t3);
        System.out.println("Bonjour,premiere valeur " + t1.t3 + "Seconde valeur : " + t1.t2);
        t3 t3 = new t3(10,20,(float)10.0,20);
        System.out.println("Reference : " + t3.getB5());
        System.out.println("Coucou : " + t3.getT1());
        System.out.println("Tu : " + t3.getT2());
        System.out.println("veux : " + t3.getT3());
    }
    
}
