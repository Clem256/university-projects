/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td7_01;

/**
 *
 * @author User
 */
public abstract class Sorcier {
    private int nBSorciers ;
    private int pv;
    protected int defense;
    public Sorcier(int pv,int defense, int nBSorcier){
        this.pv = (int) (30 + Math.random() * (60-30));
        this.defense = defense;
        this.nBSorciers = nBSorcier + 1;
    }
    public Sorcier(){
        this.pv = (int) (30 + Math.random() * (60-30));
        this.defense = defense;
        this.nBSorciers += 1;
    }

    public int getnBSorciers() {
        return nBSorciers;
    }

    public void setnBSorciers(int nBSorciers) {
        this.nBSorciers = nBSorciers;
    }

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }
    public int ent_alea(int val_min , int val_max){
        int nb = (int) (val_min + Math.random() * (val_max - val_min));
        return nb;
    }
    public int augmenteDefense(int ajout){
        int tmp = this.defense + 10;
        return tmp;
    }
    public boolean pertVie(){
        boolean res = false;
        if (this.pv != 0) {
            res = true;
        }
        return res;
    }
    public int pertVie(int pts){
        this.pv -= pts;
        if (this.pv <= 0){
            this.nBSorciers -= 1;
        }
        return pv; 
    }
    public abstract int puissance();
    public abstract int augmentepuissance(int valeur);
    public abstract boolean estPlusPuissantQue(String typeSorcier);
}
