package com.mycompany.qualitedev;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Info extends JFrame {

    JLabel poke1;
    JLabel poke2;
    JButton bouton;
    JLabel typep1;
    JLabel typep2;
    // type 1 et 2 premier poke 
    JTextField type1;
    JTextField type2;
    JTextField type3;
    JTextField type4;
    JLabel attaquep1;
    JLabel attaquep2;
    //att 1 à 4 premier poke
    JTextField att1;
    JTextField att2;
    JTextField att3;
    JTextField att4;
    JTextField att5;
    JTextField att6;
    JTextField att7;
    JTextField att8;
    // tatt1 = type att1
    JTextField tatt1;
    JTextField tatt2;
    JTextField tatt3;
    JTextField tatt4;
    JTextField tatt5;
    JTextField tatt6;
    JTextField tatt7;
    JTextField tatt8;
    JLabel chemin1Label;
    JLabel chemin2Label;
    JTextField datt1;
    JTextField datt2;
    JTextField datt3;
    JTextField datt4;
    JTextField datt5;
    JTextField datt6;
    JTextField datt7;
    JTextField datt8;

    public Info(String nom1, String nom2, String chemin1, String chemin2) {
        this.setTitle("Info complémentaire");
        init(nom1, nom2 , chemin1 , chemin2);
    }

    public void init(String nom1, String nom2, String chemin1, String chemin2) {
        poke1 = new JLabel(nom1);
        poke2 = new JLabel(nom2);

        bouton = new JButton("Valider");
        typep1 = new JLabel("Type de " + nom1);
        typep2 = new JLabel("Type de " + nom2);
        type1 = new JTextField(20);
        type2 = new JTextField(20);
        type3 = new JTextField(20);
        type4 = new JTextField(20);
        attaquep1 = new JLabel("Attaques de" + nom1);
        attaquep2 = new JLabel("Attaques de " + nom2);
        //att = attaque
        att1 = new JTextField(20);
        att2 = new JTextField(20);
        att3 = new JTextField(20);
        att4 = new JTextField(20);
        att5 = new JTextField(20);
        att6 = new JTextField(20);
        att7 = new JTextField(20);
        att8 = new JTextField(20);
        JLabel type_a1 = new JLabel("Type attaque");
        JLabel type_a2 = new JLabel("Type attaque");
        // tatt => type attaque
        tatt1 = new JTextField(20);
        tatt2 = new JTextField(20);
        tatt3 = new JTextField(20);
        tatt4 = new JTextField(20);
        tatt5 = new JTextField(20);
        tatt6 = new JTextField(20);
        tatt7 = new JTextField(20);
        tatt8 = new JTextField(20);
        JPanel p = new JPanel();
        chemin1Label = new JLabel(chemin1);
        chemin2Label = new JLabel(chemin2);
        datt1 = new JTextField(20);
        datt2 = new JTextField(20);
        datt3 = new JTextField(20);
        datt4 = new JTextField(20);
        datt5 = new JTextField(20);
        datt6 = new JTextField(20);
        datt7 = new JTextField(20);
        datt8 = new JTextField(20);
        JLabel degat1 = new JLabel("Dégats des attaques ");
        JLabel degat2 = new JLabel("Dégats des attaques ");
        p.setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();

        constraints.gridx = 0;
        constraints.gridy = 0;
        p.add(poke1, constraints);

        constraints.gridx = 1;
        constraints.gridy = 0;
        p.add(chemin1Label, constraints);
        chemin1Label.setVisible(false);

        constraints.gridx = 2;
        p.add(chemin2Label, constraints);
        chemin2Label.setVisible(false);

        constraints.gridy = 1;
        constraints.gridx = 0;
        p.add(typep1, constraints);

        constraints.gridx = 1;
        p.add(type1, constraints);

        constraints.gridx = 2;
        p.add(type2, constraints);

        constraints.gridx = 3;
        p.add(tatt1, constraints);

        constraints.gridx = 4;
        p.add(tatt2, constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        p.add(attaquep1, constraints);

        constraints.gridx = 1;
        p.add(att1, constraints);

        constraints.gridx = 2;
        p.add(att2, constraints);

        constraints.gridx = 3;
        p.add(att3, constraints);

        constraints.gridx = 4;
        p.add(att4, constraints);

        constraints.gridx = 0;
        constraints.gridy = 3;
        p.add(type_a1, constraints);

        constraints.gridx = 1;
        p.add(tatt1, constraints);
        constraints.gridx = 2;
        p.add(tatt2, constraints);
        constraints.gridx = 3;
        p.add(tatt3, constraints);
        constraints.gridx = 4;
        p.add(tatt4, constraints);
        constraints.gridx = 0;
        constraints.gridy = 5;
        p.add(poke2, constraints);
        //dégats des attaques
        constraints.gridy = 4;
        constraints.gridx = 0;
        p.add(degat1 , constraints);
        constraints.gridx = 1;
        p.add(datt1 , constraints);
        constraints.gridx = 2;
        p.add(datt2 , constraints);
        constraints.gridx = 3;
        p.add(datt3 , constraints);
        constraints.gridx = 4;
        p.add(datt4 , constraints);
        
        constraints.gridy = 6;
        constraints.gridx = 0;
        p.add(typep2, constraints);

        constraints.gridx = 1;
        p.add(type3, constraints);

        constraints.gridx = 2;
        p.add(type4, constraints);

        constraints.gridy = 7;
        constraints.gridx = 0;
        p.add(attaquep2, constraints);

        constraints.gridx = 1;
        p.add(att5, constraints);

        constraints.gridx = 2;
        p.add(att6, constraints);

        constraints.gridx = 3;
        p.add(att7, constraints);

        constraints.gridx = 4;
        p.add(att8, constraints);

        constraints.gridx = 0;
        constraints.gridy = 8;
        p.add(type_a2, constraints);

        constraints.gridx = 1;
        p.add(tatt5, constraints);
        constraints.gridx = 2;
        p.add(tatt6, constraints);
        constraints.gridx = 3;
        p.add(tatt7, constraints);
        constraints.gridx = 4;
        p.add(tatt8, constraints);
        //degats attaque
        constraints.gridy = 9;
        constraints.gridx = 0;
        p.add(degat2 , constraints);
        constraints.gridx = 1;
        p.add(datt5 , constraints);
        constraints.gridx = 2;
        p.add(datt6 , constraints);
        constraints.gridx = 3;
        p.add(datt7 , constraints);
        constraints.gridx = 4;
        p.add(datt8 , constraints);
        constraints.gridx = 2;
        
        //bouton de fin
        constraints.gridy = 10;
        p.add(bouton, constraints);

        this.setContentPane(p);

        this.pack();
        bouton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nom1 = poke1.getText();
                String nom2 = poke2.getText();

                String type_p1_a = type1.getText();
                String type_p1_b = type2.getText();
                String type_p2_a = type3.getText();
                String type_p2_b = type4.getText();
                String att_p1_1 = att1.getText();
                String att_p1_2 = att2.getText();
                String att_p1_3 = att3.getText();
                String att_p1_4 = att4.getText();
                String att_p2_1 = att5.getText();
                String att_p2_2 = att6.getText();
                String att_p2_3 = att7.getText();
                String att_p2_4 = att8.getText();
                String chemin1 = chemin1Label.getText();
                String chemin2 = chemin2Label.getText();
                //type attaque
                String tatt_p1_1 = tatt1.getText();
                String tatt_p1_2 = tatt2.getText();
                String tatt_p1_3 = tatt3.getText();
                String tatt_p1_4 = tatt4.getText();
                String tatt_p2_1 = tatt5.getText();
                String tatt_p2_2 = tatt6.getText();
                String tatt_p2_3 = tatt7.getText();
                String tatt_p2_4 = tatt8.getText();
                //dégats attaque
                String datt_p1_1 = datt1.getText();
                String datt_p1_2 = datt2.getText();
                String datt_p1_3 = datt3.getText();
                String datt_p1_4 = datt4.getText();
                String datt_p2_1 = datt5.getText();
                String datt_p2_2 = datt6.getText();
                String datt_p2_3 = datt7.getText();
                String datt_p2_4 = datt8.getText();
                // le bordel commence , transfert de toute les données
                MaFenetre mf = new MaFenetre(nom1, nom2,chemin1 , chemin2 , type_p1_a, type_p1_b, type_p2_a, type_p2_b, att_p1_1, att_p1_2, att_p1_3, att_p1_4, tatt_p1_1, tatt_p1_2, tatt_p1_3, tatt_p1_4,datt_p1_1 , datt_p1_2 , datt_p1_3 , datt_p1_4, att_p2_1, att_p2_2, att_p2_3, att_p2_4, tatt_p2_1, tatt_p2_2, tatt_p2_3, tatt_p2_4 , datt_p2_1 , datt_p2_2 , datt_p2_3 , datt_p2_4 );
                mf.setVisible(true);
                dispose(); //fermeture fenetre

            }
        });

    }
}
