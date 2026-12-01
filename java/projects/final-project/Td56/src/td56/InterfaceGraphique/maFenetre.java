/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td56.InterfaceGraphique;

import Grille.Grille;
import Grille.VisuGrille;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Clement Montagnon
 */
public class maFenetre extends JFrame {

    private String temp;
    private int temp2;
    private VisuGrille visuGrille;
    JPanel p = new JPanel();
    //1 combo 
    JComboBox<String> choix_règle;
    //5 bouton
    JButton ligne_moins;
    JButton ligne_plus;
    JButton Col_moins;
    JButton Col_plus;
    JButton Valider;
    //label
    JLabel label;
    JLabel label1;
    // texte
    JTextField ligne;
    JTextField col;
    //variable
    private String regle;

    public maFenetre() {
        this.setTitle("Tout noir ou tout blanc");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init();
    }

    public void init() {
        String[] Liste_regle = {"règle 1", "règle 2" , "règle 3" , "règle 4"};
        choix_règle = new JComboBox<>(Liste_regle);
        ligne_moins = new JButton("-");
        ligne_plus = new JButton("+");
        Col_moins = new JButton("-");
        Col_plus = new JButton("+");
        Valider = new JButton("Lancer");
        label = new JLabel("Lignes :");
        label1 = new JLabel("Colonnes :");
        ligne = new JTextField("3", 3);
        col = new JTextField("3", 3);

        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;

        cont.gridx = 0;
        cont.gridy = 0;
        cont.gridwidth = 7;
        p.add(choix_règle, cont);

        cont.gridwidth = 1;
        cont.gridy = 1;
        p.add(label, cont);
        cont.gridx = 1;
        p.add(ligne_moins, cont);
        cont.gridx = 3;
        cont.gridwidth = 2;
        p.add(ligne, cont);
        cont.gridwidth = 1;
        cont.gridx = 5;
        p.add(ligne_plus, cont);

        cont.gridy = 2;
        cont.gridx = 0;
        p.add(label1, cont);
        cont.gridx = 1;
        p.add(Col_moins, cont);
        cont.gridx = 3;
        cont.gridwidth = 2;
        p.add(col, cont);
        cont.gridwidth = 1;
        cont.gridx = 5;
        p.add(Col_plus, cont);

        cont.gridy = 3;
        cont.gridx = 0;
        cont.gridwidth = 7;
        p.add(Valider, cont);

        int nb_ligne = Integer.parseInt(ligne.getText());
        int nb_coll = Integer.parseInt(col.getText());
        visuGrille = new VisuGrille(regle , nb_ligne, nb_coll);

        cont.gridx = 8;
        cont.gridy = 0;
        cont.gridheight = 20;
        cont.gridwidth = 20;
        p.add(visuGrille, cont);

        this.setContentPane(p);
        this.pack();

        ligne_moins.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                temp = ligne.getText();
                temp2 = Integer.parseInt(temp);
                temp2 = temp2 - 1;
                if (temp2 < 3) {
                    temp2 = 3;
                    System.out.println("Impossible de descendre en dessous de 3");
                }
                temp = Integer.toString(temp2);
                ligne.setText(temp);
           
            }
        });

        ligne_plus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                temp = ligne.getText();
                temp2 = Integer.parseInt(temp);
                temp2 = temp2 + 1;
                if (temp2 > 9) {
                    temp2 = 9;
                    System.out.println("Impossible de dépasser 9");
                }
                temp = Integer.toString(temp2);
                ligne.setText(temp);
       
            }
        });

        Col_moins.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                temp = col.getText();
                temp2 = Integer.parseInt(temp);
                temp2 = temp2 - 1;
                if (temp2 < 3) {
                    temp2 = 3;
                    System.out.println("Impossible de descendre en dessous de 3");
                }
                temp = Integer.toString(temp2);
                col.setText(temp);
          
            }
        });

        Col_plus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                temp = col.getText();
                temp2 = Integer.parseInt(temp);
                temp2 = temp2 + 1;
                if (temp2 > 9) {
                    temp2 = 9;
                    System.out.println("Impossible de dépasser 9");
                }
                temp = Integer.toString(temp2);
                col.setText(temp);
                
            }
        });

        Valider.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String val = choix_règle.getSelectedItem().toString();
                if (val.equals("règle 1")){
                    regle = "regle1";
                    System.out.println("regle" + regle);

                }
                else if (val.equals("règle 2")){
                    regle = "regle2";
                    System.out.println("regle" + regle);
                }
                else if (val.equals("règle 3")){
                    regle = "regle3";
                }
                else if (val.equals("règle 4")){
                    regle = "regle4";
                }
                else {
                    System.out.println("Règle non choisie");
                    return;
                }

                int val_Ligne = Integer.parseInt(ligne.getText());
                int val1 = Integer.parseInt(col.getText());
                VisuGrille vs = new VisuGrille(regle , val_Ligne , val1);

                majVisuGrille();
                visuGrille.setRegle(regle);

                visuGrille.resetGrille();
            }
        });
    }
    public String getRegle() {
        return regle;
    }
    public void setRegle(String regle) {
        this.regle = regle;
    }
    private void majVisuGrille() {
        int l = Integer.parseInt(ligne.getText());
        int lo = Integer.parseInt(col.getText());
        visuGrille.setLigne(l);
        visuGrille.setColonne(lo);
        visuGrille.repaint();
        this.pack();
    }
}
