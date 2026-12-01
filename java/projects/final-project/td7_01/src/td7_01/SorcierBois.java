/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td7_01;

/**
 *
 * @author User
 */
public class SorcierBois extends Sorcier{
    private double densite;
    public SorcierBois(int pv, int defense,int nBSorcier , double densite) {
        super(pv, defense,nBSorcier);
        this.densite = 2 + Math.random() * 2;
        this.defense = 60;
  
    }

    public double getDensite() {
        return densite;
    }

    public void setDensite(double densite) {
        this.densite = densite;
    }
    @Override
    public String toString(){
        String texte = " ";
        texte = texte + "Bois" + "\t" + "Pv : "  + getPv() + "\t" + "Def : " + this.defense + "\t" + "Puiss : " + puissance() ;
       return texte; 
    }
    @Override
    public int puissance(){
        int puiss = (this.defense * (int) this.densite )/ 3;
        return puiss;
    }

    @Override
    public int augmentepuissance(int valeur) {
        int puiss = (int) ((this.densite + 10.0) / 10);
        return puiss;
    }
    @Override
    public boolean estPlusPuissantQue(String typeSorcier){
        boolean res = false;
        if (typeSorcier == "SorcierEau"){
             res = true;
        }
        return res;
    }
}
