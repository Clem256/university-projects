public class Fichier extends Composant{
    private String nom;
    private String type;

    public Fichier(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    @Override
    public int compte() {
        return 1;
    }
}
