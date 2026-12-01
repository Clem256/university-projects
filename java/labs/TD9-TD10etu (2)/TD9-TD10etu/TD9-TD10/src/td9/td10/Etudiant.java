/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td9.td10;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author User
 */
public class Etudiant extends JFrame implements KeyListener {

    JFrame f = new JFrame();
    private ArrayList<String> liste_individu = new ArrayList<String>();

    public Etudiant(String txt) {
        System.out.println(txt);
        liste_individu.add(txt);
        table();
    }

    public void table() {
        int nb_ligne = liste_individu.size();

        Object[][] val = new Object[nb_ligne][1];
        String val_col = "Eudiant";
        DefaultTableModel Modele_t = new DefaultTableModel(val, val);
        JTable table = new JTable(Modele_t);
        JScrollPane scroll = new JScrollPane(table);
        f.add(table , BorderLayout.CENTER);
        f.add(scroll, BorderLayout.CENTER);

    }

    @Override
    public void keyTyped(KeyEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        switch (code) {
            case KeyEvent.VK_L:
                
                System.out.println("L pressée");
                f.setVisible(true);
                f.pack();
            default :
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
