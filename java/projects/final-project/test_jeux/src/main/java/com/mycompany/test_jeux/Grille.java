public class Grille {
    private int[][] grille;
    private int nbLignes;
    private int nbColonnes;

    public Grille(int nbLignes, int nbColonnes) {
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        grille = new int[nbLignes][nbColonnes];
    }

    public int getNbLignes() {
        return nbLignes;
    }

    public int getNbColonnes() {
        return nbColonnes;
    }

    public int getCouleur(int ligne, int colonne) {
        return grille[ligne][colonne];
    }

    public void changerCouleur(int ligne, int colonne) {
        grille[ligne][colonne] = 1 - grille[ligne][colonne];
    }

    public void appliquerRegle1(int ligne, int colonne) {
        changerCouleur(ligne, colonne);
        if (ligne > 0) changerCouleur(ligne - 1, colonne);
        if (ligne < nbLignes - 1) changerCouleur(ligne + 1, colonne);
        if (colonne > 0) changerCouleur(ligne, colonne - 1);
        if (colonne < nbColonnes - 1) changerCouleur(ligne, colonne + 1);
    }

    public void appliquerRegle2(int ligne, int colonne) {
        if (ligne > 0) changerCouleur(ligne - 1, colonne);
        if (ligne < nbLignes - 1) changerCouleur(ligne + 1, colonne);
        if (colonne > 0) changerCouleur(ligne, colonne - 1);
        if (colonne < nbColonnes - 1) changerCouleur(ligne, colonne + 1);
    }

    public void reset() {
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                grille[i][j] = 0;
            }
        }
    }

    public void setDimensions(int nbLignes, int nbColonnes) {
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        grille = new int[nbLignes][nbColonnes];
        reset();
    }
}
