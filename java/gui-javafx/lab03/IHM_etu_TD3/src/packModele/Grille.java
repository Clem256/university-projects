/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package packModele;


import java.util.Random;


public class Grille {

    private int nbCouleurs;
    private Carte grille[][];

    /**
     * Constructeur
     *
     * @param nbCouleurs nbre de couleurs initialement [1;4]
     */
    public Grille(int nbCouleurs) {
        if (nbCouleurs >= 1 && nbCouleurs <= 4) {
            this.nbCouleurs = nbCouleurs;
        } else {
            this.nbCouleurs = 1;
        }
        initGrille();
    }

    /**
     * Mutateur nbre de couleurs. Réinitialise la grille en conséquence
     *
     * @param nbCouleurs nbre de couleurs initialement [1;4]
     */
    public void setNbCouleurs(int nbCouleurs) {
        if (nbCouleurs >= 1 && nbCouleurs <= 4) {
            this.nbCouleurs = nbCouleurs;
            initGrille();
        }
    }

    /**
     * Initialise la grille avec les cartes
     */
    private void initGrille() {
        this.grille = new Carte[this.nbCouleurs][8];
        for (int i = 0; i < this.nbCouleurs; ++i) {
            for (int j = 0; j < 8; ++j) {
                this.grille[i][j] = new Carte(j + 7, Couleur.values()[i]);
            }
        }
        //on mélange
        Random r = new Random(System.currentTimeMillis());
        int lig, col;
        Carte temp;
        for (int i = 0; i < this.nbCouleurs; ++i) {
            for (int j = 0; j < 8; ++j) {
                lig = r.nextInt(this.nbCouleurs);
                col = r.nextInt(8);
                temp = this.grille[i][j];
                this.grille[i][j] = this.grille[lig][col];
                this.grille[lig][col] = temp;
            }
        }
    }

    /**
     * Accesseur au nombre de couleurs
     *
     * @return le nombre de couleurs [1;4]
     */
    public int getNbCouleurs(Object selectedItem) {
        return nbCouleurs;
    }
    
    /**
     * Accesseur à une carte (repérée ligne,colonne)
     * @param ligne ligne de la carte
     * @param colonne colonne de la carte
     * @return la carte voulue, null si pb de valeur pour ligne,colonne
     */
    public Carte getCarte(int ligne, int colonne) {
        try {
                return grille[ligne][colonne];
        } catch (Exception ex) {
            return null;
        }
    }

    /**
     * Supprime une carte (repérée ligne,colonne) si aucune carte n'est de
     * valeur strictement inférieure dans le reste de la grille
     *
     * @param ligne ligne de la carte à supprimer
     * @param colonne colonne de la carte à supprimer
     * @return true si la suppression a été faite, false sinon
     */
    public boolean supprimerCarte(int ligne, int colonne) {
        try {
            if (grille[ligne][colonne] == null) {
                return false;
            }
            for (int i = 0; i < this.nbCouleurs; ++i) {
                for (int j = 0; j < 8; ++j) {
                    if (grille[ligne][colonne].compareTo(grille[i][j]) > 0) { //il existe une carte pour laquelle grille[ligne][colonne] a une valeur supérieure (strictement)
                        return false;
                    }
                }
            }
            //toutes les cartes restantes dans la grille sont supérieures ou égales (en valeur)
            grille[ligne][colonne] = null;
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Redéfinition de toString
     * @return 
     */
    @Override
    public String toString() {
        String s="";
        for(int i=0;i<this.nbCouleurs;++i){
            for(Carte c:grille[i]){
                s+=c+"\t";
            }
            s+="\n";
        }
        return s;
    }

    public int getNbCouleurs() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
