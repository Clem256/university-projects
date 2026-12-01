/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projet_pokemon;

/**
 *
 * @author p0000000
 */
public class Projet_Pokemon {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Pokemon Gobou = new Pokemon("Gobou","Eau", "", 80,12, 15, 14, 13, 11);
        Gobou.addForce("Feu");
        Gobou.addFaiblesse("Plante");
        Pokemon Flammiaou = new Pokemon("Flammiaou","Feu", "", 72,14, 13, 21, 6, 9);
        Flammiaou.addFaiblesse("Eau");
        Gobou.attaque(Flammiaou);
        Gobou.attaque(Flammiaou);
        Gobou.attaque(Flammiaou);
        Gobou.attaque(Flammiaou);
        Pokemon Vipeliere = new Pokemon("Vipeliere","Plante", "",72,14, 13, 21, 6, 9);
        Vipeliere.addForce("Eau");
        Vipeliere.addFaiblesse("Feu");
        Gobou.attaque(Vipeliere);
        
    }
    
}
