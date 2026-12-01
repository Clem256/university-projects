/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td7_01;

/**
 *
 * @author User
 */
public class SorcierEau extends Sorcier{
    private int volume;
    public SorcierEau(int pv, int defense, int nBSorcier , int volume) {
        super(pv, defense, nBSorcier);
        this.volume = (int)(50 + Math.random() * (200-50));
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
    public String toString(){
        String texte = " ";
        texte = texte + "Eau" + "\t" + "Pv : "  + getPv() + "\t" + "Def : " + this.defense + "\t" + "Puiss : " + puissance() ;
       return texte; 
    }
    public int puissance(){
        int puiss = (this.defense * this.volume) / 100;
        return puiss;
    }

    @Override
    public int augmentepuissance(int valeur) {
       int puiss = (this.volume + valeur ) * 4;
       return puiss;
    }
        @Override
    public boolean estPlusPuissantQue(String typeSorcier){
        boolean res = false;
        if (typeSorcier == "SorcierFeu"){
             res = true;
        }
        return res;
    }
}
