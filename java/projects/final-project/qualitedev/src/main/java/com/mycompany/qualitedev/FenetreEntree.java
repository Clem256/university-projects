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
    JLabel statP1;
    JLabel statP2;
    JTextField pv;
    JTextField att;
    JTextField def;
    JTextField att_spe;
    JTextField def_spe;
    JTextField speed;
    JTextField pv1;
    JTextField att1;
    JTextField def1;
    JTextField att_spe1;
    JTextField def_spe1;
    JTextField speed1;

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
        statP1 = new JLabel("Stats");

        pv = new JTextField("pv",20);
        att = new JTextField("att",20);
        def = new JTextField("def",20);
        att_spe = new JTextField("att_spe",20);
        def_spe = new JTextField("def_spe",20);
        speed = new JTextField("speed",20);

        statP2 = new JLabel("Stats");
        pv1 = new JTextField("pv",20);
        att1 = new JTextField("att",20);
        def1 = new JTextField("def",20);
        att_spe1 = new JTextField("att_spe",20);
        def_spe1 = new JTextField("def_spe",20);
        speed1 = new JTextField("speed",20);
        //placement
        //manque les stats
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
        p.add(statP1 , cont);
        cont.gridx = 1;
        p.add(pv , cont);
        cont.gridx = 2;
        p.add(att , cont);
        cont.gridx = 3;
        p.add(def , cont);
        cont.gridx = 4;
        p.add(att_spe , cont);
        cont.gridx = 5;
        p.add(def_spe , cont);
        cont.gridx = 6;
        p.add(speed , cont);
        
        
        
        
        
        
        
        
        
        //2nd poke
        cont.gridx = 0;
        cont.gridy = 3;
        p.add(Poke2, cont);
        cont.gridx = 1;
        p.add(poke2, cont);
        cont.gridx = 2;
        p.add(img2, cont);
        cont.gridx = 3;
        p.add(chemin_img2, cont);
        cont.gridy = 4;
        cont.gridx = 0;
        p.add(statP2 , cont);
        cont.gridx = 1;
        p.add(pv1 , cont);
        cont.gridx = 2;
        p.add(att1 , cont);
        cont.gridx = 3;
        p.add(def1 , cont);
        cont.gridx = 4;
        p.add(att_spe1 , cont);
        cont.gridx = 5;
        p.add(def_spe1 , cont);
        cont.gridx = 6;
        p.add(speed1 , cont);
        
        cont.gridx = 3;
        cont.gridy =5;
        p.add(bouton, cont);

        bouton.addActionListener((ActionEvent e) -> {
            String nom1 = poke1.getText();
            String nom2 = poke2.getText();
            String chemin1 = chemin_img1.getText();
            String chemin2 = chemin_img2.getText();
            String pv_p1 = pv.getText();
            String att_p1 = att.getText();
            String def_p1 = def.getText();
            String att_spe_p1 = att_spe.getText();
            String def_spe_p1 = def_spe.getText();
            String vit_p1 = speed.getText();
            String pv_p2 = pv1.getText();
            String att_p2 = att1.getText();
            String def_p2 = def1.getText();
            String att_spe_p2 = att_spe1.getText();
            String def_spe_p2 = def_spe1.getText();
            String vit_p2 = speed1.getText();
            Info information = new Info(nom1, nom2, chemin1, chemin2 , pv_p1 , pv_p2); //transfert donnée
            information.setVisible(true); //ouverture de la 2nd fenetre
            Combat com = new Combat(pv_p1, att_p1, def_p1, att_spe_p1, def_spe_p1, vit_p1 , pv_p2 , att_p2 , def_p2 , att_spe_p2 , def_spe_p2 , vit_p2);
          
            
            dispose(); //fermeture fenetre
        });

        this.setContentPane(p);
        this.pack();
    }
    public int getPv1() {
        return Integer.parseInt(pv.getText());
    }

    public void setPv1(int pv1) {
        this.pv.setText(String.valueOf(pv1));
    }

    public int getAtt1() {
        return Integer.parseInt(att.getText());
    }

    public void setAtt1(int att1) {
        this.att.setText(String.valueOf(att1));
    }

    public int getDef1() {
        return Integer.parseInt(def.getText());
    }

    public void setDef1(int def1) {
        this.def.setText(String.valueOf(def1));
    }

    public int getAttSpe1() {
        return Integer.parseInt(att_spe.getText());
    }

    public void setAttSpe1(int att_spe1) {
        this.att_spe.setText(String.valueOf(att_spe1));
    }

    public int getDefSpe1() {
        return Integer.parseInt(def_spe.getText());
    }

    public void setDefSpe1(int def_spe1) {
        this.def_spe.setText(String.valueOf(def_spe1));
    }

    public int getSpeed1() {
        return Integer.parseInt(speed.getText());
    }

    public void setSpeed1(int speed1) {
        this.speed.setText(String.valueOf(speed1));
    }

    public int getPv2() {
        return Integer.parseInt(pv1.getText());
    }

    public void setPv2(int pv2) {
        this.pv1.setText(String.valueOf(pv2));
    }

    public int getAtt2() {
        return Integer.parseInt(att1.getText());
    }

    public void setAtt2(int att2) {
        this.att1.setText(String.valueOf(att2));
    }

    public int getDef2() {
        return Integer.parseInt(def1.getText());
    }

    public void setDef2(int def2) {
        this.def1.setText(String.valueOf(def2));
    }

    public int getAttSpe2() {
        return Integer.parseInt(att_spe1.getText());
    }

    public void setAttSpe2(int att_spe2) {
        this.att_spe1.setText(String.valueOf(att_spe2));
    }

    public int getDefSpe2() {
        return Integer.parseInt(def_spe1.getText());
    }

    public void setDefSpe2(int def_spe2) {
        this.def_spe1.setText(String.valueOf(def_spe2));
    }

    public int getSpeed2() {
        return Integer.parseInt(speed1.getText());
    }

    public void setSpeed2(int speed2) {
        this.speed1.setText(String.valueOf(speed2));
    }
}
