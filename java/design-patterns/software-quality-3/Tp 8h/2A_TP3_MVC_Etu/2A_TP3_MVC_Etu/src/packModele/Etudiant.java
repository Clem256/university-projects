package packModele;

public class Etudiant {
    private int numero;
    private String prenom;
    private String nom;
    private String bac;
    private int departement;
    public Etudiant(int numero, String prenom, String nom, String bac, int departement) {
        this.numero = numero;
        this.prenom = prenom;
        this.nom = nom;
        this.bac = bac;
        this.departement = departement;
    }
    public String toString(){
        return  numero + " - "+ nom + " "+ prenom + "(" + departement + ")";
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getBac() {
        return bac;
    }

    public void setBac(String bac) {
        this.bac = bac;
    }

    public int getDepartement() {
        return departement;
    }

    public void setDepartement(int departement) {
        this.departement = departement;
    }
}