/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp02;

/**
 *
 * @author User
 */
public class MaDate {
    private int jour, mois, annee;

    /* Constructeurs */

    public MaDate() {
        jour=mois=1;
        annee=1970;
    }

    public MaDate(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    /* Getters / Setters */

    public int getJour() {
        return jour;
    }

    public void setJour(int jour) {
        this.jour = jour;
    }

    public int getMois() {
        return mois;
    }

    public void setMois(int mois) {
        this.mois = mois;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    /**
     * Affichage
     * @return la chaine à afficher
     */

    public String toString(){
        String s=Jours.values()[numeroJour()]+" ";
        if(jour<10)
            s+="0";
        s+=jour+"/";
        if(mois<10)
            s+="0";
        s+=mois+"/"+annee;
        return s;
    }

    private int numeroJour(){
        if(mois>=3){
            return (23*mois/9+jour+4+annee+annee/4-annee/100+annee/400-2)%7;
        }else{
            return (23*mois/9+jour+4+annee+(annee-1)/4-(annee-1)/100+(annee-1)/400)%7;
        }
    }

    /**
     * Vérifie l'ordre de 2 Date: this et une Date passée
     * @param date la date à comparer
     * @return true si this est avant la date date, false sinon
     */
    public boolean estAvant(MaDate date){
        if(this.annee<date.annee)
            return true;
        if(this.annee>date.annee)
            return false;
        if(this.mois<date.mois)
            return true;
        if(this.mois>date.mois)
            return false;
        if(this.jour<date.jour)
            return true;
        if(this.jour>date.jour)
            return false;
        return false;
    }

    /**
     * Vérifie l'égalité de 2 dates: this et une date passée
     * @param date la date à comparer
     * @return true si les dates sont égales, false sinon
     */
    public boolean estEgale(MaDate date){
        return this.annee==date.annee && this.mois==date.mois && this.jour==date.jour;
    }
}