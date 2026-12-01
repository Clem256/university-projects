package com.mycompany.qualitedev;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public final class NomPokemon extends JFrame {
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
    /**
     * Constructeur de la classe , qui appelle la fonction d'initiation de l'interface graphique
     */
    public NomPokemon() {
        this.setTitle("Choix pokemon");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init();
    }
    /**
     * Méthode qui initialise les différents éléments graphiques de la première fenetre
     */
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
        p.setLayout(new GridBagLayout()); 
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
        //action lors de l'utilisation d'un bouton
        bouton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //récupération des valeurs pour la prochaine fenetre
                String nom1 = poke1.getText();
                String nom2 = poke2.getText();
                String chemin1 = chemin_img1.getText();
                String chemin2 = chemin_img2.getText();
                attaque Instanceattaque = new attaque(nom1, nom2 , chemin1 , chemin2); //transfert donnée
                Instanceattaque.setVisible(true);
                dispose();
                
            }
        });

        this.setContentPane(p);
        this.pack();
    }
}
