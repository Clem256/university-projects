/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package entre;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Entre {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Test static");
        staticc.bonjour();
        System.out.println(staticc.cc);
        System.out.println("Test protected");
        Personn p = new Personn(50,100,150);
        System.out.println("Nom" + p.fname);
        staticc s = new staticc(10,20,30);
        staticc s2 = new staticc(100,200);
        staticc s3 = new staticc(1000);
        if (s3 instanceof Personn){
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("tutu");
        cars.add("opel");
        cars.add("Open");
        System.out.println(cars.get(0));
        cars.set(0,"HHHH");
        System.out.println(cars);
        cars.remove(0);
        System.out.println(cars);
        int taille = cars.size();
        System.out.println(taille);
        cars.clear();
        System.out.println(cars);
    }
    
}
