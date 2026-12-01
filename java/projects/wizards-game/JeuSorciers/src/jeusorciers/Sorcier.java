package jeusorciers ;

public abstract class Sorcier {
    private static int nbSorciers = 0 ;
    private int ptsVie ;
    protected int defense ;
    
    public static int ent_alea(int val_min, int val_max) {
        double alea = Math.random() ;
        return val_min + (int) ( alea*(val_max - val_min + 1) ) ;
    }
    
    public Sorcier() {
        this.ptsVie = Sorcier.ent_alea(30, 60) ;
        Sorcier.nbSorciers++ ;
    }
    
    @Override
    public String toString() {
        String affiche = "PV : " + this.ptsVie + "\t\t" ;
        affiche += "Def : " + this.defense + "\t\t" ;
        affiche += "Puiss : " + this.puissance() ;
        return affiche ;
    }

    public static int getNbSorciers() {
        return Sorcier.nbSorciers ;
    }

    private void augmenteDefense(int ajout) {
        this.defense += ajout ;
    }

    public boolean enVie() {
        return this.ptsVie > 0 ;
    }

    private void perdVie(int pts) {
        this.ptsVie -= pts ;
        if (!(this.enVie()))
            Sorcier.nbSorciers-- ;
    }
    
    public abstract int puissance() ;
    
    public abstract void augmentePuissance(int valeur) ;
    
    public abstract boolean estPlusPuissantQue(Sorcier sorc) ;
    
    public double bonus(Sorcier defenseur) {
        if ( this.estPlusPuissantQue(defenseur) )
            return 1.2 ;
        else if ( defenseur.estPlusPuissantQue(this) )
            return 0.8 ;
        else
            return 1.0 ;
    }

    public int combat(Sorcier defenseur) {
        int attaque = (int) (this.puissance() * this.bonus(defenseur) * (0.8 + Math.random()*0.4)) ;
        attaque = attaque - defenseur.defense ;
        if (attaque <= 0) {
            defenseur.augmenteDefense(3) ;
            return -2 ;
        }
        else {
            defenseur.perdVie(attaque) ;
            if (defenseur.enVie()) {
                this.augmentePuissance(2) ;
                return 1 ;
            }
            else {
                this.augmentePuissance(6) ;
                return 3 ;
            }
        }
    }
}
