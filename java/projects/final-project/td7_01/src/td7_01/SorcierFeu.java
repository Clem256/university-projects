/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td7_01;

/**
 *
 * @author User
 */
public class SorcierFeu extends Sorcier {
    private int temp;
    public SorcierFeu(int temp,int defense , int pv , int nBSorcier ){
        super(pv,defense,nBSorcier);
        this.temp = (int)(20 + Math.random() * (80-20));
        this.defense = 40;
    }

    public int getTemp() {
        return temp;
    }

    public void setTemp(int temp) {
        this.temp = temp;
    }
    public String toString(){
        String texte = " ";
        texte = texte + "Feu" + "\t" + "Pv : "  + getPv() + "\t" + "Def : " + this.defense + "\t" + "Puiss : " + puissance() ;
       return texte; 
    }
    public int puissance(){
        int puiss = (this.defense * this.temp ) / 30;
        return puiss;
    }

    @Override
    public int augmentepuissance(int valeur) {
        int puiss = (this.temp + valeur);
        return puiss;
    }
        @Override
    public boolean estPlusPuissantQue(String typeSorcier){
        boolean res = false;
        if (typeSorcier == "SorcierBois"){
             res = true;
        }
        return res;
    }
}
