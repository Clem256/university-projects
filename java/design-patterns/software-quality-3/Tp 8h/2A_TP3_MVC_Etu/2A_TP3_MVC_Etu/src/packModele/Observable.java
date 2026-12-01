package packModele;
public interface Observable {

    public void notifyObservateurs() ;

    public void addObserveur(Observateur o) ;

    public void supprObserveur(Observateur o);
}