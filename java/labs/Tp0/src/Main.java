public class Main {
    private int jour, mois, annee;

    /* Constructeur */

    public Main() {
        jour = 1;
        mois = 1;
        annee = 1970;

        System.out.println(jour + "/" + mois + "/" + annee);
    }
    public int getJour() {
        return this.jour;
    }

    public int getMois() {
        return this.mois;
    }

    public int getAnnee() {
        return this.annee;
    }

    public int setJour(int jour) {
        this.jour = jour;
        return jour;
    }

    public int setMois(int mois) {
        this.mois = mois;
        return mois;
    }

    public int setAnnee(int annee) {
        this.annee = annee;
        return annee;
    }

    public void dateActuelle(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
        System.out.println(jour + "/" + mois + "/" + annee);
    }
    private int numeroJour(){
        if (mois>=3)
            return (23*mois/9+jour+4+annee+annee/4-annee/100+annee/400-2)%7;
        else
            return (23*mois/9+jour+4+annee+(annee-1)/4-annee/100+(annee-1)/400)%7;
    }

    public boolean estAvant(Main date){
        if (this.annee < date.annee){
            return true;        }
        else {
            return false;
        }
        if (this.mois < date.mois){
            return true;        }
        else {
            return false;
        }
        if (this.jour < date.jour){
            return true;        }
        else {
            return false;
        }
    }
    public boolean estEgal(Main date){
        if (this.annee == date.annee){
            return true;        }
        else {
            return false;
        }
        if (this.mois == date.mois){
            return true;        }
        else {
            return false;
        }
        if (this.jour == date.jour){
            return true;        }
        else {
            return false;
        }
    }
    }
    public static void main(String[] args) {
        Main date = new Main();
        date.dateActuelle(1, 2, 2000);

    }
}
