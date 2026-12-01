/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exopizzas_vue;

import exopizzas_modele.Boite;
import exopizzas_modele.Pizza;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

public class MaFenetre extends JFrame {
    JFrame jf = new JFrame();
    private ArrayList<Pizza> listePizzas = new ArrayList();
    JPanel p = new JPanel();
    private JComboBox nb;
    private String j;
    private String nombre[] = new String[100];
    JButton raz = new JButton("RAZ");
    JButton valider = new JButton("Valider");
    JLabel valeur = new JLabel();
    private int cpt1;
    private int cpt2;
    private double res;
    JOptionPane jop;
    JMenu menu;

    public MaFenetre() {
        this.setTitle("Pizza helper");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ajoutPizza("Quatre fromage", "Tomate , Parmesan , Mozzarella , Cheddar , Gorgonzola ", 8.0);
        ajoutPizza("Diabolico", "Mozarella , Tomate , jambon , Oeuf", 11.0);
        ajoutPizza("Hawaienne", "Tomate , Mozzarella , Jambon , Ananas", 9.0);
        ajoutPizza("Reine", "Tomate , Mozzarella , Jambon , Champignons", 9.0);
        ajoutPizza("Margherita", "Tomate , Mozzarella , Basilic", 7.0);
        ajoutPizza("Calzone", "Tomate , Mozzarella , Jambon , Champignons", 10.0);
        init();
    }

    public void init() {
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;


        JMenu menu;
        JMenuItem i1, i2, i3, i4, i5;

        JFrame f = new JFrame("Pizza");
        JMenuBar mb = new JMenuBar();
        menu = new JMenu("Menu");

        i1 = new JMenuItem("Ajouter");
        i2 = new JMenuItem("Modifier");
        i3 = new JMenuItem("Supprimer");

        menu.add(i1);
        menu.add(i2);
        menu.add(i3);


        mb.add(menu);
        f.setJMenuBar(mb);
        f.setSize(400, 400);
        f.setLayout(null);

        JToolBar toolBar = new JToolBar();
        toolBar.add(mb);
        cont.gridx = 0;
        cont.gridy = 0;

        p.add(toolBar, cont);
        cont.gridx = 0;
        for (int i = 0; i < listePizzas.size(); i++) {
            cpt1 = i;
            Pizza pizza = listePizzas.get(i);
            String txt = pizza.getNom() + pizza.getIngredients() + pizza.getTarif() + "€";
            JLabel l = new JLabel(txt);
            cont.gridy = i + 1;
            p.add(l, cont);
        }
        for (int i = 0; i < listePizzas.size(); i++) {
            cont.gridy = i + 1;
            cont.gridx = 1;
            cpt2 = i;
            for (int j = 0; j <= 9; j++) {

                nombre[j] = Integer.toString(j);
                nb = new JComboBox(nombre);
            }
            p.add(nb, cont);
        }
        cont.gridx = 3;
        cont.gridy = 1;
        raz.setBackground(Color.red);
        p.add(raz, cont);
        cont.gridy = 2;
        valider.setBackground(Color.green);
        p.add(valider, cont);
        cont.gridy = 3;
        p.add(valeur, cont);


        i1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Boite b = new Boite();
                b.setVisible(true);
            }
        });
        raz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supprimerPizza(p, cont);

            }
        });
        this.setContentPane(p);
        this.pack();

        valider.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double totalSum = 0;
                for (int i = 0; i < listePizzas.size(); i++) {
                    Pizza pizza = listePizzas.get(i);
                    int selectedNumber = Integer.parseInt(nb.getSelectedItem().toString());
                    totalSum += selectedNumber * pizza.getTarif();
                }
                valeur.setText("" + totalSum);
            }
        });

    }

    /**
     * Ajoute une pizza à la liste
     *
     * @param nomPizza
     * @param ingredients
     * @param tarif
     */
    public void ajoutPizza(String nomPizza, String ingredients, double tarif) {
        listePizzas.add(new Pizza(nomPizza, ingredients, tarif));
    }

    public void supprimerPizza(JPanel p, GridBagConstraints cont) {
        for (int i = 0; i < listePizzas.size(); i++) {

            String txt = " ";
            JLabel l = new JLabel(txt);
            cont.gridy = i;
            p.add(l, cont);
        }
    }

    public double getPrix(Pizza pizza) {
        return pizza.getTarif() * Double.valueOf(Integer.parseInt(nb.getSelectedItem().toString()));
    }
}
