package jeusorciers;

public class SorcierEau extends Sorcier {
    private int volume ;
    
    public SorcierEau() {
        this.defense = 50 ;
        this.volume = Sorcier.ent_alea(50, 200) ;
    }
    
    @Override
    public String toString() {
        return "eau\t" + super.toString() ;
    }
    
    @Override
    public int puissance() {
        return (int) (this.defense * this.volume / 100.0) ;
    } ;
    
    @Override
    public void augmentePuissance(int valeur) {
        this.volume = this.volume + 4 * valeur ;
    } ;
    
    @Override
    public boolean estPlusPuissantQue(Sorcier sorc) {
        return sorc instanceof SorcierFeu ;        
    };
    
}
