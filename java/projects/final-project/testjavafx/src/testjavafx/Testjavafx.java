/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testjavafx;

/**
 *
 * @author User
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Testjavafx {
    public static void main(String[] args) {
        // Création de la première JFrame
        JFrame frame1 = new JFrame("Première JFrame");
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setSize(300, 200);

        // Création du panneau pour la première JFrame
        JPanel panel1 = new JPanel();
        JLabel label1 = new JLabel("Première JFrame");
        panel1.add(label1);
        JButton switchButton = new JButton("Aller à JFrame 2");
        panel1.add(switchButton);

        // Ajout d'un événement pour passer à la deuxième JFrame lors du clic sur le bouton
        switchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Fermeture de la première JFrame
                frame1.dispose();

                // Création de la deuxième JFrame
                JFrame frame2 = new JFrame("Deuxième JFrame");
                frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame2.setSize(300, 200);

                // Création du panneau pour la deuxième JFrame
                JPanel panel2 = new JPanel();
                JLabel label2 = new JLabel("Deuxième JFrame");
                panel2.add(label2);
                JButton switchBackButton = new JButton("Retour à JFrame 1");
                panel2.add(switchBackButton);

                // Ajout d'un événement pour revenir à la première JFrame lors du clic sur le bouton
                switchBackButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Fermeture de la deuxième JFrame
                        frame2.dispose();
                        
                        // Réouverture de la première JFrame
                        frame1.setVisible(true);
                    }
                });

                // Ajout du panneau à la deuxième JFrame
                frame2.add(panel2);
                
                // Affichage de la deuxième JFrame
                frame2.setVisible(true);
            }
        });

        // Ajout du panneau à la première JFrame
        frame1.add(panel1);

        // Affichage de la première JFrame
        frame1.setVisible(true);
    }
}

