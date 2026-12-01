package packControleur;

import packModele.Etudiant;
import packModele.Promotion;

public class ControleurAjoutList extends AbstractControleur{

    public ControleurAjoutList(Promotion p) {
        super(p);
    }
    public void control(Etudiant etu){
        p.ajout(etu);
        p.notifyObservateurs();
    }
}
