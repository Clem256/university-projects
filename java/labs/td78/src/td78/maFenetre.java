/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td78;

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * @author User
 */
public class maFenetre extends JFrame {

    static JFrame f;
    static JList liste;
    static DefaultListModel modele;

    static DefaultComboBoxModel modele_box;

    static JComboBox box;
    private String ville[] = {"Paris", "Lyon", "Marseille", "Toulouse", "Nice", "Nantes", "Strasbourg", " Montpellier", "Bordeaux", "Lille"};
    JPanel p = new JPanel();
    JLabel l_ville = new JLabel("Liste des villes");
    private String nom_ville;
    JLabel choix;
    JButton ajouter = new JButton("Ajouter");
    JButton supprimer = new JButton("Supprimer");
    JTextField val_aj = new JTextField(5);
    JLabel ville1 = new JLabel("Ville sélectionner :");

    JLabel ville2 = new JLabel("Ville sélectionner en combo");
    private String ville_selec;
    JTextField filtre = new JTextField();
    public maFenetre() {
        this.setTitle("JList test");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        f = new JFrame("Test JList");
        modele = new DefaultListModel();
        liste = new JList(modele);
        modele_box = new DefaultComboBoxModel();
        box = new JComboBox(modele_box);
        for (String v : ville) {
            modele.addElement(v);
        }
        for (String v : ville) {
            modele_box.addElement(v);
        }
        liste = new JList(modele);
        box = new JComboBox(modele_box);
        init();

    }

    public void init() {
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;


        JLabel title = new JLabel("Liste des ville");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        cont.gridx = 1;
        cont.gridy = 0;
        p.add(title, cont);



        liste.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        cont.gridx = 1;
        cont.gridy = 1;

        p.add(liste, cont);
        liste.setSelectedIndex(0);

        liste.addListSelectionListener(new ListSelectionListener(){

            public void valueChanged(ListSelectionEvent e){
                if(!e.getValueIsAdjusting()){
                   choix.setText("Ville sélectionner :" + liste.getSelectedValue());
                }
                ville_selec = (String) liste.getSelectedValue();
            }
        });

    
        cont.gridheight = 1;
        cont.gridwidth = 1;
        JScrollPane sc = new JScrollPane(liste);
        liste.setVisibleRowCount(4);
        getContentPane().add(sc);
        cont.gridx = 0;
        cont.gridy = 2;
        p.add(sc, cont);

        cont.gridy = 4;
        cont.gridwidth = 3;
         p.add(filtre , cont);
        VilleModel vm = new VilleModel(ville);
         filtre.getDocument().addDocumentListener(new DocumentListener() {
             @Override
             public void insertUpdate(DocumentEvent e) {
                 vm.filter(filtre.getText());
             }

             @Override
             public void removeUpdate(DocumentEvent e) {
                vm.filter(filtre.getText());
             }

             @Override
             public void changedUpdate(DocumentEvent e) {

                vm.filter(filtre.getText());
             }
         });
        cont.gridwidth = 1;
        cont.gridy = 5;
        cont.gridx = 0;
        p.add(val_aj , cont);
        cont.gridx = 1;
        p.add(ajouter , cont);
        cont.gridx = 2;
        p.add(supprimer , cont);

        cont.gridx = 1;
        cont.gridy = 6;
        p.add(box , cont);
        ville1.setHorizontalAlignment(SwingConstants.CENTER);
        cont.gridy = 7;
        p.add(ville1 , cont);
        ville2.setHorizontalAlignment(SwingConstants.CENTER);
        cont.gridy = 8;
        p.add(ville2 , cont);
        ajouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String val = val_aj.getText();
                ajouterElement(val);
            }
        });
        supprimer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String val = val_aj.getText();
                supprimerElement(val);
            }
        });
        box.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ville1.setText("Ville sélectionner :" + ville_selec);
                ville1.setHorizontalAlignment(SwingConstants.CENTER);
                ville2.setText("Ville sélectionner en combo :" + box.getSelectedItem());
                ville2.setHorizontalAlignment(SwingConstants.CENTER);
            }
        });
        this.setContentPane(p);
        this.pack();
    }
    public void ajouterElement(String element){
            modele.addElement(element);
            modele_box.addElement(element);
    }
    public void supprimerElement(String element){

        modele.removeElement(element);
        modele_box.removeElement(element);
    }
}
