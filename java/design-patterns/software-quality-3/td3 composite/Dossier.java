import java.util.ArrayList;

public class Dossier extends Composant{
    private String nom;
    private ArrayList<Composant> liste;

    public Dossier(String nom) {
         liste = new ArrayList<>();
        this.nom = nom;
    }
    public void ajouter(Composant composant){
        liste.add(composant);

    }
    public void retirer(Composant composant){
        liste.remove(composant);
    }
    @Override
    public int compte() {
        int som=0;
        for (Composant c : liste){
            som+=c.compte();
        }
        return som;
    }
}
