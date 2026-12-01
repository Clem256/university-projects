package observateur;

public interface Observable {
    void addObservateur(observateur observateur);
    void removeObservateur(observateur observateur);
    void notifyObservateurs();
}
