package td1213;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Operation {

    public int montant;
    public int jour, mois, annee;

    public Operation(int montant, int jour, int mois, int annee) {
        this.montant = montant;
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    public int getMontant() {
        return montant;
    }

    public void setMontant(int montant) {
        this.montant = montant;
    }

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
    public String date(int jour,int mois,int annee){
    return this.jour + "/" + this.mois + "/" + this.annee;
}

}

class DateException extends Exception {
    public DateException(String message) {
        super(message);
    }
}

class MontantException extends Exception {
    public MontantException(String message) {
        super(message);
    }
}

