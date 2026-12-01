/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.qualitedev;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;

/**
 *
 * @author User
 */

public class FenetreEntree extends JFrame {
    JLabel label;
    JLabel Poke1;
    JLabel Poke2;
    JButton bouton;
    JTextField poke1;
    JTextField poke2;
    JLabel img1;
    JLabel img2;
    JTextField chemin_img1;
    JTextField chemin_img2;

    public FenetreEntree() {
        this.setTitle("Choix pokemon");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init();
    }

    public void init() {
        label = new JLabel("Choix des pokemon", SwingConstants.CENTER);

        Poke1 = new JLabel("Entrez votre premier pokemon");
        Poke2 = new JLabel("Entrer le 2nd pokemon");
        poke1 = new JTextField();
        poke1.setColumns(20);
        poke2 = new JTextField();
        poke2.setColumns(20);
        bouton = new JButton("Valider");
        JPanel p = new JPanel();
        img1 = new JLabel("Chemin image :");
        img2 = new JLabel("Chemin image :");
        chemin_img1 = new JTextField(20);
        chemin_img2 = new JTextField(20);
        //placement
        p.setLayout(new GridBagLayout()); // à ne pas oublier
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;
        p.add(label);
        cont.gridx = 0;
        cont.gridy = 1;
        p.add(Poke1, cont);
        cont.gridx = 1;
        cont.gridy = 1;
        p.add(poke1, cont);
        cont.gridx = 2;
        cont.gridy = 1;
        p.add(img1, cont);
        cont.gridx = 3;
        cont.gridy = 1;
        p.add(chemin_img1, cont);
        cont.gridx = 0;
        cont.gridy = 2;
        p.add(Poke2, cont);
        cont.gridx = 1;
        cont.gridy = 2;
        p.add(poke2, cont);
        cont.gridx = 2;
        cont.gridy = 2;
        p.add(img2, cont);
        cont.gridx = 3;
        cont.gridy = 2;
        p.add(chemin_img2, cont);
        cont.gridx = 1;
        cont.gridy = 3;
        p.add(bouton, cont);

        bouton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nom1 = poke1.getText();
                String nom2 = poke2.getText();
                String chemin1 = chemin_img1.getText();
                String chemin2 = chemin_img2.getText(); // il manque le transfert des chemins pour maFenetre et pour les ImageIcon
                Info information = new Info(nom1, nom2 , chemin1 , chemin2); //transfert donnée
                information.setVisible(true); //ouverture de la 2nd fenetre
                dispose(); //fermeture fenetre
                
            }
        });

        this.setContentPane(p);
        this.pack();
    }
}
