/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package figuregeo;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public abstract class Figuregeo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
           Sphere s = new Sphere(6.0);
           System.out.println("Volume " + s.calculVolume());
           System.out.println("Surface " + s.calculSurface());
           System.out.println("Symétrique  " + s.estSymetrique());
           System.out.println("------------------------------------------------");
           Rectangle R = new Rectangle(3,4);
           System.out.println("Perimetre " + R.calculePerimetre());
           System.out.println("Surface " + R.calculSurface());
           System.out.println("Symétrie " + R.estSymetrique());
           System.out.println("------------------------------------------------");
           carree c = new carree(4,5);
           System.out.println("Surface " + c.calculSurface());
           System.out.println("Perimetre " + c.calculePerimetre());
           System.out.println("Symétrique : " + c.estSymetrique());
           System.out.println("------------------------------------------------");
           Segment seg = new Segment(9);
           System.out.println("Peri" + seg.calculerPeri());
           System.out.println("Peri" + seg.estSymetrique());
           System.out.println("------------------------------------------------");
           Parralepipede pd1 = new Parralepipede(10.0,14.18,39.45); 
           Parralepipede pd2 = new Parralepipede(10.0,14.18);
           System.out.println(" Seg :" + pd2.CalcParralepipede());
           System.out.println("Surf " + pd1.CalcSurf());
           System.out.println("Vol " + pd1.CalcVolume());
           System.out.println("Symétrique : " + pd1.estSymetrique());
           System.out.println("------------------------------------------------");
           Triangle t1 = new Triangle(18.30,8.10,9.90);
           Triangle t2 = new Triangle(18.30,8.10);
           System.out.println("Peri : " + t1.calcPeri());
           System.out.println(" Surface : " + t2.calcSurface());
           System.out.println("Symetrique :" + t1.estSymetrique());
           System.out.println("------------------------------------------------");
           Cercle c1 = new Cercle(7);
           System.out.println(" Peri :" + c1.periCercle());
           System.out.println(" Peri :" + c1.volCercle());
           System.out.println(" Symetrique : " + c1.estSymetrique());
         
    }
   
}
