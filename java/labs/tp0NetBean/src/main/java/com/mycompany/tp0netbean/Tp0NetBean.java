public class Main {
    private int jour,mois,annee;

    /*Constructeur*/
    public int MaDate(){
        jour = 1;
        mois = 1;
        annee = 1970;
        System.out.println(jour+"/"+mois+"/"+annee);
        return 0;
    }

    public int getjour(){
        return this.jour;
    }
    public int getmois(){
        return this.mois;
    }
    public int getannee(){
        return this.annee;
    }
    public int setjour(int jour){
        this.jour = jour;
        return jour;
    }
    public int setmois(int mois){
        this.mois = mois;
        return mois;
    }
    public int setannee(int annee){
        this.annee = annee;
        return annee;
    }
    public int Dateactu(int jour, int mois, int annee){
        this.jour =mois;
        this.mois = mois ;
        this.annee = annee;
        System.out.println(jour+"/"+mois+"/"+annee);
        return 0;
    }
    public void main(String[] args) {
        System.out.println("Hello World!");
        MaDate();
        this.Dateactu(01,02,2000);

    }
}
