package com.mycompany.tp02;
public class Horaire {
    private int heure, minute;

    /**
     * Constructeur par défaut
     */
    public Horaire() {
        heure=minute=0;
    }

    /**
     * Constructeur
     */
    public Horaire(int heure, int minute) {
        this.heure = heure;
        this.minute = minute;
    }

    /** Getters / Setters
     */
    public int getHeure() {
        return heure;
    }

    public void setHeure(int heure) {
        this.heure = heure;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    /**
     * Affichage
     * @return la chaine à afficher
     */
    public String toString(){
        String s="";
        if(heure<10)
            s+="0";
        s+=heure+":";
        if(minute<10)
            s+="0";
        s+=minute;
        return s;
    }

    /**
     * Vérifie l'ordre de 2 horaires: this et un horaire passé
     * @param h l'horaire à comparer
     * @return true si this est avant l'horaire h, false sinon
     */
    public boolean estAvant(Horaire h){
        return this.heure*60+this.minute<h.heure*60+h.minute;
    }

    /**
     * Vérifie l'égalité de 2 horaires: this et un horaire passé
     * @param h l'horaire à comparer
     * @return true si les horaires sont égaux, false sinon
     */
    public boolean estEgal(Horaire h){
        return this.heure*60+this.minute == h.heure*60+h.minute;
    }
}