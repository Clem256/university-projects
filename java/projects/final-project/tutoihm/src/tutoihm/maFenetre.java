/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tutoihm;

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
import javax.swing.border.BevelBorder;

/**
 *
 * @author User
 */
public class maFenetre extends JFrame implements ActionListener , FocusListener {
    JTextField txt;
    JButton bouton;
    JLabel label;
    public maFenetre(){
        //personnalisee
        this.setTitle("Test");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init();
        //ajout des ecouteur
        bouton.addActionListener(this);
        //ecouteur type focus
        txt.addFocusListener(this);
    }
    public void init(){
        //création composant
        txt = new JTextField("texte par défaut");
        txt.setColumns(10);
        bouton = new JButton("Bouton");
        label = new JLabel("Texte");
        label.setBorder(new BevelBorder(1));
        
        // récupérer le panneau existant : this.getContentPane();
        //création du panneau
        JPanel p = new JPanel();
        
        //ajout du gestionnaire de placement
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        
        //Placement des composants
        //meme taille 
        cont.fill = GridBagConstraints.BOTH;
        cont.gridx = 0;
        cont.gridy = 0;
        p.add(txt, cont);
        cont.gridx = 1;
        cont.gridy = 0;
        p.add(bouton,cont);
        
        cont.gridx = 0;
        cont.gridy = 1;
        p.add(label , cont);
        
        //fixer le panneau dans la JFrame
        
        this.setContentPane(p);
        //redimensionner auto la fenetre
        this.pack();
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == bouton ){
            label.setText(txt.getText());
        }
    }

    @Override
    public void focusGained(FocusEvent e) {
        if ( e.getSource()==txt){
            txt.setText("");
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
    }
    
}
