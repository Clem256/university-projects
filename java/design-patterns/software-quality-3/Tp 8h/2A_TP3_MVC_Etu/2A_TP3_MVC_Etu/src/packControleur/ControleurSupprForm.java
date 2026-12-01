package packControleur;

import packModele.Promotion;
import packModele.Etudiant;
import packVue.VueListe;

public class ControleurSupprForm {
    private final Promotion promotion;

    public ControleurSupprForm(Promotion promotion) {
        this.promotion = promotion;
    }

    public void control(String num, VueListe vueListe) {
        try {
            int numero = Integer.parseInt(num);
            Etudiant etudiant = promotion.recherche(String.valueOf(numero));
            if (etudiant != null) {
                System.out.println("ok");
                promotion.getEtudiants().remove(etudiant);
                vueListe.remplissageListe(promotion.getEtudiants());
                promotion.notifyObservateurs();
            } else {
                System.err.println("pas ok");
            }
        } catch (NumberFormatException e) {
            System.err.println("Num invalide");
        }
    }
}