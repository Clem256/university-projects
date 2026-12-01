package packControleur;

import packModele.Etudiant;
import packModele.Promotion;
import packVue.VueListe;
import javax.swing.*;
import java.util.List;

public class ControleurSuppressionList extends AbstractControleur {
    private JList<Etudiant> liste;
    private List<Etudiant> etudiants;
    private VueListe vueListe;

    public ControleurSuppressionList(Promotion p) {
        super(p);
    }

    public void control(JList<Etudiant> liste, List<Etudiant> etudiants, VueListe vueListe) {
        this.liste = liste;
        this.etudiants = etudiants;
        this.vueListe = vueListe;
        if (etudiants != null){
            p.supprimer(liste, etudiants, vueListe);
        }
        p.notifyObservateurs();
    }
}