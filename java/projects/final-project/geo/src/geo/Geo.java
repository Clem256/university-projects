/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package geo;

/**
 *
 * @author User
 */
public class Geo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Cercle");
        Cercle c = new Cercle(50);
        System.out.println(c.toString());
        Segment s = new Segment(50);
        System.out.println("Segment");
        System.out.println(s.toString());
        Rectangle r = new Rectangle(50, 50);
        System.out.println("Rectangle");
        System.out.println(r.toString());
        Carree ca = new Carree(50, 50);
        System.out.println("Carree");
        System.out.println(ca.toString());
        Triangle t = new Triangle(50, 50, 50);
        System.out.println("Triangle");
        System.out.println(t.toString());
        PPD ppd = new PPD(50, 50, 50);
        System.out.println("PPD");
        System.out.println(ppd.toString());
        Sphere sp = new Sphere(50);
        System.out.println("Sphere ");
        System.out.println(sp.toString());
                
    }
    
}
