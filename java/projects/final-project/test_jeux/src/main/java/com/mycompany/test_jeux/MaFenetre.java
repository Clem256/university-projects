/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test_jeux;

/**
 *
 * @author User
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MaFenetre extends JFrame {
    private JTextField txtLignes;
    private JTextField txtColonnes;
    private JComboBox<String> comboRegle;
    private JButton btnLancer;
    private VisuGrille visuGrille;
    
    public MaFenetre() {
        setTitle("Paramètres du Jeu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        // Créer les composants
        txtLignes = new JTextField("3", 2);
        txtColonnes = new JTextField("3", 2);
        comboRegle = new JComboBox<>(new String[] {"Règle 1", "Règle 2"});
        btnLancer = new JButton("Lancer");

        JButton btnPlusLignes = new JButton("+");
        JButton btnMoinsLignes = new JButton("-");
        JButton btnPlusColonnes = new JButton("+");
        JButton btnMoinsColonnes = new JButton("-");

        JLabel lblLignes = new JLabel("Lignes");
        JLabel lblColonnes = new JLabel("Colonnes");

        // Ajouter les composants au conteneur
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 4, 10, 10));
        
        panel.add(lblLignes);
        panel.add(btnMoinsLignes);
        panel.add(txtLignes);
        panel.add(btnPlusLignes);
        
        panel.add(lblColonnes);
        panel.add(btnMoinsColonnes);
        panel.add(txtColonnes);
        panel.add(btnPlusColonnes);

        panel.add(new JLabel("Règle"));
        panel.add(comboRegle);
        panel.add(new JLabel());
        panel.add(btnLancer);

        add(panel, BorderLayout.NORTH);
        
        // Ajouter les listeners pour les boutons + et -
        btnPlusLignes.addActionListener(e -> incrementer(txtLignes));
        btnMoinsLignes.addActionListener(e -> decrementer(txtLignes));
        btnPlusColonnes.addActionListener(e -> incrementer(txtColonnes));
        btnMoinsColonnes.addActionListener(e -> decrementer(txtColonnes));

        // Ajouter listener au bouton lancer
        btnLancer.addActionListener(e -> lancerJeu());

        // Initialiser la grille
        visuGrille = new VisuGrille(3, 3);
        add(visuGrille, BorderLayout.CENTER);
    }

    private void incrementer(JTextField textField) {
        int valeur = Integer.parseInt(textField.getText());
        if (valeur < 9) {
            textField.setText(String.valueOf(valeur + 1));
        }
    }

    private void decrementer(JTextField textField) {
        int valeur = Integer.parseInt(textField.getText());
        if (valeur > 3) {
            textField.setText(String.valueOf(valeur - 1));
        }
    }

    private void lancerJeu() {
        int lignes = Integer.parseInt(txtLignes.getText());
        int colonnes = Integer.parseInt(txtColonnes.getText());
        visuGrille.setDimensions(lignes, colonnes);
        visuGrille.resetGrille();
        visuGrille.repaint();
    }


}
