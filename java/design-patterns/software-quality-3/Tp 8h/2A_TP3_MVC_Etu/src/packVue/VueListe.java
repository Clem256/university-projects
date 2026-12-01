package packVue;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

import packControleur.ControleurSuppressionList;
import packModele.Etudiant;
import packModele.Observateur;
import packModele.Promotion;


public class VueListe extends AbstractVue implements Observateur {
    private List<Etudiant> etudiants = new ArrayList<>();
    private final JList liste;
    private final JButton btSuppr = new JButton("Supprimer");
    VueListe vueListe = VueListe.this;
    public VueListe(List<Etudiant> etudiants) {
        this.etudiants = etudiants;
        for (int i = 0 ; i < etudiants.size() ; i++){
            System.out.println(etudiants.get(i));

        }
        liste = new JList();
        remplissageListe(etudiants);
        liste.setLayoutOrientation(JList.VERTICAL);
   //     liste.setVisibleRowCount(getHeight());
        JScrollPane scrollPane = new JScrollPane(liste);
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.BOTH;
        gc.gridx = 0;
        gc.gridy = 0;
        this.add(scrollPane, gc);
        gc.gridx = 0;
        gc.gridy = 1;
        this.add(btSuppr, gc);
       // liste.setPreferredSize(new Dimension (150,500));
        remplissageListe(etudiants);
        this.pack();
        liste.setVisibleRowCount(this.getHeight()/8);
        this.pack();

        btSuppr.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ControleurSuppressionList cont = new ControleurSuppressionList(new Promotion());
                cont.control(liste , etudiants , VueListe.this);

            }
        });
    }

    public void remplissageListe( List<Etudiant> etudiants) {
        liste.removeAll();
        liste.setListData(etudiants.toArray());
    }
    @Override
    public void update() {
        remplissageListe(etudiants);
    }
}
