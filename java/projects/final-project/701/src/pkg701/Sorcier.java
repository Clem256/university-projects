/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg701;

/**
 *
 * @author User
 */
public class Sorcier {
    private int defense;
    private int hp;
    private static int nbSorcier = 0;
    public static int aleatoire(int min, int max) {
        double alea = Math.random();
        return min + (int) (alea * (max - min + 1));
    }
    public static double daleatoire(int v_min, int v_max) {
        double alea = Math.random();
        return (int) (v_min + (double) (alea * (v_max - v_min + 1)));
    }
    public Sorcier(){
        this.hp = Sorcier.aleatoire(30,60);
        Sorcier.nbSorcier++;
    }
    public void SorcierBois(){
        double densite;
        this.defense = 60;
        this.densite = Sorcier.daleatoire(2,4);


    }
    public void SorcierFeu(){
        double temperature;
        this.defense = 40;
        this.temperature = Sorcier.aleatoire(20,80);
    }
    public void SorcierEau(){
        int volume;
        this.defense = 50;
        this.volume = aleatoire(50,200);
    }
    
}