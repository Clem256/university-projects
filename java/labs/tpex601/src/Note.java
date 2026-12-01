/**
 *
 * @author User
 */
public class Note {
    private String nom;
    private double Valeur;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getValeur() {
        return Valeur;
    }

    public void setValeur(double Valeur) {
        this.Valeur = Valeur;
    }
    public String toString(){
        String texte = " ";
        texte = texte + "Nom :" + nom + "\n";
        texte = texte + "Valeur :" + Valeur;
        return texte;
    }
}
