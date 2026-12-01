package exopizzas_modele;

import exopizzas_vue.MaFenetre;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Boite extends JDialog implements ActionListener {

    Pizza pizza = null;
    JButton btAnnuler = new JButton("annuler");
    JButton btValider = new JButton("valider");
    JLabel nom = new JLabel("Nom :");
    JTextField nom_p = new JTextField(20);
    JLabel Prix = new JLabel("Prix :");
    JTextField prix_p = new JTextField(10);
    JPanel p = new JPanel();
    JLabel Ingredients = new JLabel("Ingredients");
    JTextArea jt = new JTextArea(5  , 20);

    public Boite() {
        btAnnuler.addActionListener(this);
        btValider.addActionListener(this);
        init();
    }

    public void init() {
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;
        cont.gridx = 0;
        cont.gridy = 0;
        p.add(nom, cont);
        cont.gridx = 1;
        p.add(nom_p, cont);
        cont.gridy = 1;
        cont.gridx = 0;
        p.add(Prix, cont);
        cont.gridx = 1;
        p.add(prix_p, cont);
        cont.gridy = 2;

        cont.gridx = 0;
        p.add(Ingredients, cont);
        cont.gridx = 0;
        cont.gridy = 3;

        p.add(jt, cont);
        cont.gridwidth = 1;
        cont.gridheight = 1;
        cont.gridx = 0;
        cont.gridy = 4;
        p.add(btAnnuler, cont);
        cont.gridx = 1;
        p.add(btValider, cont);

        this.setContentPane(p);
        this.pack();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btAnnuler) {
            pizza = null;
            this.setVisible(false);
        }
        if (e.getSource() == btValider) {
            System.out.println(nom_p.getText() + jt.getText() + prix_p.getText());
            double price = Double.parseDouble(prix_p.getText()); // Parse as double
            int priceInt = (int) price;
            pizza = new Pizza(nom_p.getText(), jt.getText(), priceInt); //nouvelle pizza
            this.setVisible(false);
        }
    }

    public Pizza showDialog() {
        this.setVisible(true);
        return pizza;
    }

}
