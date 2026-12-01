package jeusorciers;
import java.util.ArrayList ;

public class Joueur {
    private final String nom ;
    private int nbPoints ;
    private ArrayList<Sorcier> sorciers = new ArrayList<>() ;
    
    public Joueur(String nom) {
        this.nom = nom ;
        this.nbPoints = 0 ;
    }
    
    @Override
    public String toString() {
        return this.nom + " : " + this.nbPoints + " points" ;
    }
    
    public int getNbPoints() {
        return this.nbPoints ;
    }
    
    public String getNom() {
        return this.nom ;
    }
    
    public void genereSorciers(int nbSorciers) {
        int tirage ;
        if (this.sorciers.isEmpty()) {
            for (int i=0 ; i < nbSorciers ; i++) {
                tirage = Sorcier.ent_alea(1, 3) ;
                switch (tirage) {
                    case 1 -> this.sorciers.add(new SorcierBois()) ;
                    case 2 -> this.sorciers.add(new SorcierFeu()) ;
                    case 3 -> this.sorciers.add(new SorcierEau()) ;
                }
            }
            
        }
    }
    
    public void afficheSorcier(int i) {
        System.out.println("\t" + (i) + " " + this.sorciers.get(i-1)) ;
    }
    
    public void afficheSorciers() {
        System.out.println("Sorciers de " + this.nom + " :") ;
        if (this.sorciers.isEmpty()) {
            System.out.println("\taucun") ;
        }
        else {
            for (int i=1 ; i <= this.sorciers.size() ; i++) {
                this.afficheSorcier(i) ;
            }
        }
    }
    
    private Sorcier choisirAttaquant(int i) {
        return this.sorciers.get(i) ;
    }
    
    private Sorcier choisirDefenseur(Joueur adverse, int j) {
        return adverse.choisirAttaquant(j) ;
    }
    
    public void attaque(Joueur adverse, int numAttaquant, int numDefenseur) {
        Sorcier attaquant = this.choisirAttaquant(numAttaquant - 1) ;
        Sorcier defenseur = this.choisirDefenseur(adverse, numDefenseur - 1) ;
        this.nbPoints += attaquant.combat(defenseur) ;
        if (!(defenseur).enVie())
            adverse.sorciers.remove(numDefenseur - 1) ;
    }    
}
