package sortieminibus;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import sortieminibus.dao.OracleDataSourceDAO;
import sortieminibus.dao.IMiniBusDAO;
import appli.dao.oracle.OracleMiniBusDAO;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import sortieminibus.metier.MiniBus;

/**
 * Main application window.
 */
public class FenetreAppli extends JFrame {

    private static List<MiniBus> ListeBus = new ArrayList<>();
    private final List<MiniBus> listeClasseMetier;
    private static IMiniBusDAO classeMetierDAO;
    private static Connection connexionBD;
    private int index = 0;
    private JTextField nbbubu;
    private JTextField nbplapla;
    JFrame f = new JFrame();

    public FenetreAppli() {
        listeClasseMetier = classeMetierDAO.getMiniBusMetier();
        initComponents();
        MajTextField(index);
    }

    private void initComponents() {
        f.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        f.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        gbc.gridx = 1;
        gbc.gridy = 0;
        JLabel title = new JLabel("Liste des minibus :");
        f.add(title, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel num = new JLabel("Numéro des minibus :");
        f.add(num, gbc);
        gbc.gridx = 1;
        nbbubu = new JTextField();
        f.add(nbbubu, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel place = new JLabel("Numéro des places :");
        f.add(place, gbc);
        gbc.gridx = 1;
        nbplapla = new JTextField();
        f.add(nbplapla, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        JButton but1 = new JButton("<");
        f.add(but1, gbc);
        gbc.gridx = 1;
        JButton but2 = new JButton(">");
        f.add(but2, gbc);
        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        f.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        but1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (index > 0) {
                    index--;
                    MajTextField(index);
                }
            }
        });
        but2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (index < ListeBus.size() - 1) {
                    index++;
                    MajTextField(index);
                }
            }
        });
    }

    private void MajTextField(int index) {
        MiniBus bus = ListeBus.get(index);
        nbbubu.setText(bus.getNomMinibus());
        nbplapla.setText(String.valueOf(bus.getCapacite()));
    }

    private void formWindowClosing(java.awt.event.WindowEvent evt) {
        int option = JOptionPane.showConfirmDialog(this,
                "Voulez vous vraiment quitter?",
                "titre",
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            quitter();
        }
        else {
        }
    }

    private void quitter() {
        try {
            if (connexionBD != null && !connexionBD.isClosed()) {
                connexionBD.close();
            }
        } catch (SQLException ex) {
            System.out.println("erreur" + ex.getMessage());
        } finally {
            System.exit(0);

        }
    }

    public static void main(String[] args) {
        try {
            OracleDataSourceDAO dataSourceDAO = OracleDataSourceDAO.getOracleDataSourceDAO();
            connexionBD = dataSourceDAO.getConnection();
            classeMetierDAO = new OracleMiniBusDAO();
            classeMetierDAO.setConnection(connexionBD);
            ListeBus = classeMetierDAO.getMiniBusMetier();
            System.out.println("Print liste minibus");
            for (int i = 0; i < ListeBus.size(); i++) {
                System.out.println(ListeBus.get(i));
            }
            FenetreAppli f = new FenetreAppli();
        } catch (SQLException ex) {
            Logger.getLogger(FenetreAppli.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showInputDialog(null, "Erreur loger", "Erreur");
        }
    }
}
