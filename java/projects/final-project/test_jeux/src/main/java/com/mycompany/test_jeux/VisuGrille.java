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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VisuGrille extends JComponent {


    public VisuGrille(int nbLignes, int nbColonnes) {
        grille = new Grille(nbLignes, nbColonnes);
        setPreferredSize(new Dimension(nbColonnes * 50, nbLignes * 50));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int col = e.getX() / 50;
                int row = e.getY() / 50;
                if (col < grille.getNbColonnes() && row < grille.getNbLignes()) {
                    grille.changerCouleur(row, col);
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                g2d.setColor(grille.getCouleur(i, j) == 0 ? Color.BLACK : Color.WHITE);
                g2d.fillRect(j * 50, i * 50, 50, 50);
                g2d.setColor(Color.BLUE);
                g2d.drawRect(j * 50, i * 50, 50, 50);
            }
        }
    }

    public void setDimensions(int nbLignes, int nbColonnes) {
        grille.setDimensions(nbLignes, nbColonnes);
        setPreferredSize(new Dimension(nbColonnes * 50, nbLignes * 50));
        revalidate();
        repaint();
    }

    public void resetGrille() {
        grille.reset();
    }
}
