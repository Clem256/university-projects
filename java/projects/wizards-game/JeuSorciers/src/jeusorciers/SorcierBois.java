package jeusorciers;

public class SorcierBois extends Sorcier {
    private double densite ;
    
    public SorcierBois(){
        this.defense = 60 ;
        this.densite = 2 + Math.random()*2 ;
    }
    
    @Override
    public String toString() {
        return "bois\t" + super.toString() ;
    }
    
    @Override
    public int puissance() {
        return (int) (this.defense * this.densite / 3.0) ;
    }
    
    @Override
    public void augmentePuissance(int valeur) {
        this.densite = this.densite + valeur / 10.0 ;
    };
    
    @Override
    public boolean estPlusPuissantQue(Sorcier sorc) {
        return sorc instanceof SorcierEau ;        
    };
    
}
