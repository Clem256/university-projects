package jeusorciers;

public class SorcierFeu extends Sorcier {
    private int temperature ;
    
    public SorcierFeu() {
        this.defense = 40 ;
        this.temperature = Sorcier.ent_alea(20, 80) ;
    }
    
    @Override
    public String toString() {
        return "feu\t" + super.toString() ;
    }
    
    @Override
    public int puissance() {
        return (int) (this.defense * this.temperature / 30.0) ;
    };
    
    @Override
    public void augmentePuissance(int valeur) {
        this.temperature = this.temperature + valeur ;
    };
    
    @Override
    public boolean estPlusPuissantQue(Sorcier sorc) {
        return sorc instanceof SorcierBois ;        
    };
    
}
