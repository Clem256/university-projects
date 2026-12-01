/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package packVue;

import java.awt.Button;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import packModele.Carte;
import packModele.Grille;

public class MaFenetre extends JFrame implements ActionListener {

    private Grille grille;

    private VueCarte VueGrille[][];
    JPanel p = new JPanel();

    JButton button = new JButton();
    JLabel label = new JLabel("Nb de couleur");
    JLabel nbc = new JLabel("0");
    JLabel nbc1 = new JLabel("Nb de coups");
    String valbase[] = {"1", "2", "3", "4"};
    JComboBox box = new JComboBox(valbase);

    JLabel label2 = new JLabel("Nb de couleur");

    public MaFenetre(Grille grille) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.grille = grille;

        initialisationVue();

        //à compléter si besoin
    }

    private void initialisationVue() {
        this.setTitle("Jeu avec " + grille.getNbCouleurs(box.getSelectedItem()) + " couleurs");

        p.setLayout(new GridBagLayout()); // faire attention à ne pas l'oublier 
        GridBagConstraints gx = new GridBagConstraints();
        gx.fill = GridBagConstraints.BOTH;
        gx.insets = new Insets(5, 5, 5, 5);
        VueGrille = new VueCarte[grille.getNbCouleurs(box.getSelectedItem())][8];
        for (int i = 0; i < grille.getNbCouleurs(box.getSelectedItem()); ++i) {
            gx.gridy = i;
            for (int j = 0; j < 8; ++j) {
                gx.gridx = j;
                VueGrille[i][j] = new VueCarte(grille.getCarte(i, j));
                p.add(VueGrille[i][j], gx);
            }

        }
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.VERTICAL;
        cont.gridwidth = 3;
        cont.gridx = 0;
        cont.gridy = 3;
        button.setText("Réinitialisation");
        p.add(button, cont);
        cont.gridx = 3;
        cont.fill = GridBagConstraints.BOTH;
        p.add(label, cont);
        label.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(0, 0, 0)));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        cont.gridx = 6;
        cont.gridwidth = 2;
        p.add(box, cont);
        cont.gridy = 4;
        cont.gridx = 0;
        p.add(nbc1, cont);
        cont.gridx = 1;
        p.add(nbc, cont);
        this.setContentPane(p);
        this.pack();

        button.addActionListener(new ActionListener() { //bouton écouter par
            @Override
            public void actionPerformed(ActionEvent e) {
                p.removeAll();
//                int val =((Integer) box.getSelectedItem()); //création du nombre de ligne en fonction des couleurs , marche 
//                grille.getNbCouleurs(val); 
                initialisationVue();
            }
        });

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public class EcouteurCarte implements MouseListener {

        @Override
        public void mouseClicked(MouseEvent e) {

        }

        @Override
        public void mousePressed(MouseEvent e) {
            boolean reste = false;
            ImageIcon icone;
            nbc.setText(Integer.toString(1 + Integer.parseInt(nbc.getText())));
            
            for (int i = 0; i < grille.getNbCouleurs(); i++) {
                for (int j = 0; j < 8; j++) {
                    if (e.getSource() == VueGrille[i][j]) {
                        
                        if (grille.supprimerCarte(i, j)) {
                            // icone=new ImageIcon(getClass().getResource("../images/dos.png")); // a utiliser quelque part d'autre
                            VueGrille[i][j].setCarte(null);
                           
                        }
                    }
                }
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void mouseExited(MouseEvent e) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

    }
}
