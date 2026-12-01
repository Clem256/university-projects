package com.mycompany.qualitedev;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class MaFenetre extends JFrame implements ActionListener, FocusListener {

    JTextField txt;
    JButton b1;
    JLabel label;

    public MaFenetre(String nom1, String nom2, String chemin1, String chemin2, String type_p1_a, String type_p1_b, String type_p2_a, String type_p2_b, String att_p1_1, String att_p1_2, String att_p1_3, String att_p1_4, String tatt_p1_1, String tatt_p1_2, String tatt_p1_3, String tatt_p1_4, String datt_p1_1, String datt_p1_2, String datt_p1_3, String datt_p1_4, String att_p2_1, String att_p2_2, String att_p2_3, String att_p2_4, String tatt_p2_1, String tatt_p2_2, String tatt_p2_3, String tatt_p2_4, String datt_p2_1, String datt_p2_2, String datt_p2_3, String datt_p2_4) {

        this.setTitle("1v1 pokemon");
 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init(nom1, nom2,chemin1 , chemin2 , type_p1_a, type_p1_b, type_p2_a, type_p2_b, att_p1_1, att_p1_2, att_p1_3, att_p1_4, tatt_p1_1, tatt_p1_2, tatt_p1_3, tatt_p1_4,datt_p1_1 , datt_p1_2 , datt_p1_3 , datt_p1_4, att_p2_1, att_p2_2, att_p2_3, att_p2_4, tatt_p2_1, tatt_p2_2, tatt_p2_3, tatt_p2_4 , datt_p2_1 , datt_p2_2 , datt_p2_3 , datt_p2_4 );

    }
    public void init(String nom1, String nom2, String chemin1, String chemin2, String type_p1_a, String type_p1_b, String type_p2_a, String type_p2_b, String att_p1_1, String att_p1_2, String att_p1_3, String att_p1_4, String tatt_p1_1, String tatt_p1_2, String tatt_p1_3, String tatt_p1_4, String datt_p1_1, String datt_p1_2, String datt_p1_3, String datt_p1_4, String att_p2_1, String att_p2_2, String att_p2_3, String att_p2_4, String tatt_p2_1, String tatt_p2_2, String tatt_p2_3, String tatt_p2_4, String datt_p2_1, String datt_p2_2, String datt_p2_3, String datt_p2_4){
        ArrayList<String> attaque1 = new ArrayList<String>();
        ArrayList<String> attaque2 = new ArrayList<String>();
        ArrayList<String> degat1 = new ArrayList<String>();
        ArrayList<String> degat2 = new ArrayList<String>();
        int currentHP = 0;
        int HP = 0;
        String pv = currentHP + "/" + HP;
        JLabel l = new JLabel(nom1 + "              " + "Pv : " + pv);
        JLabel label = new JLabel("");
        JLabel label2 = new JLabel("");
        JLabel label3 = new JLabel("");
        JPanel p = new JPanel();
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;
        cont.gridx = 0;
        cont.gridy = 0;
        p.add(l, cont);

        // ajout image
        ImageIcon poke1 = new ImageIcon(chemin1);
        label.setIcon(poke1);
        cont.gridx = 0;
        cont.gridy = 1;
        p.add(label, cont);
        attaque1.add(att_p1_1);
        attaque1.add(att_p1_2);
        attaque1.add(att_p1_3);
        attaque1.add(att_p1_4);
        degat1.add(datt_p1_1);
        degat1.add(datt_p1_2);
        degat1.add(datt_p1_3);
        degat1.add(datt_p1_4);
        // case en dessous de l'image 1
        for (int i = 0; i < 4; i++) {
            String valeur = attaque1.get(i)  + "               " + degat1.get(i);
            JButton b = new JButton(valeur);
            cont.gridy = i + 2;
            p.add(b, cont);
        }
//        ImageIcon vs = new ImageIcon("vs.png");
//        label3.setIcon(vs);
//        cont.gridx = 1;
//        cont.gridy = 1;
//        p.add(label3, cont);

        int currentHP2 = 0;
        int HP2 = 0;
        String pv2 = currentHP2 + "/" + HP2;
        JLabel l1 = new JLabel(nom2 + "              " + "Pv : " + pv2);
        cont.gridx = 2;
        cont.gridy = 0;
        p.add(l1, cont);
        ImageIcon poke2 = new ImageIcon(chemin2);

        label2.setIcon(poke2);
        cont.gridy = 1;
        p.add(label2, cont);
        attaque2.add(att_p2_1);
        attaque2.add(att_p2_2);
        attaque2.add(att_p2_3);
        attaque2.add(att_p2_4);
        degat2.add(datt_p2_1);
        degat2.add(datt_p2_2);
        degat2.add(datt_p2_3);
        degat2.add(datt_p2_4);
        // case en dessous de l'image 2
        for (int i = 0; i < 4; i++) {
            String valeur = attaque2.get(i) + "               " + degat2.get(i);
            JButton b1 = new JButton(valeur);
            cont.gridy = i + 2;
            p.add(b1, cont);
        }

        this.setContentPane(p);
        this.pack();
    }
   
    @Override
    public void actionPerformed(ActionEvent e) {
        
    }

    @Override
    public void focusGained(FocusEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void focusLost(FocusEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
