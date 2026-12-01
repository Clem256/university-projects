package packVue;

import java.util.List;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import packModele.Promotion;

public class MainWindow extends JFrame {

    private final VueFormulaire form;
    private final VueCamembertChart camemb;
    private final VueListe liste;
    private final VueHistogrammeChart histo;

    public MainWindow(Promotion promotion) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(new JDesktopPane());
        this.setTitle("Statistiques d'une promotion de BUT");

        form = new VueFormulaire(promotion);
        this.add(form);
        form.setTitle("Saisie d'étudiants");
        form.setVisible(true);
        form.setLocation(0, 0);

        camemb = new VueCamembertChart(promotion);
        promotion.addObserveur(camemb);

        this.add(camemb);
        camemb.setTitle("Départements d'origine");
        camemb.setVisible(true);
        camemb.setLocation(0, form.getHeight());

        histo = new VueHistogrammeChart(promotion);
        promotion.addObserveur(histo);
        this.add(histo);
        histo.setTitle("Bacs d'origine");
        histo.setVisible(true);
        histo.setLocation(camemb.getWidth(), form.getHeight());

        liste = new VueListe(promotion.getEtudiants());
        promotion.addObserveur(liste);
        this.add(liste);
        liste.setTitle("Liste des étudiants");
        liste.setLocation(camemb.getWidth() + histo.getWidth(), 0);
        liste.setVisible(true);

        this.pack();
        this.setSize(camemb.getWidth() + histo.getWidth() + liste.getWidth() + 18,
                form.getHeight() + camemb.getHeight() + 45);
    }
}
