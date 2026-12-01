package td9.td10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.UIManager.*;

public class StudentClubSurvey extends JFrame {

    private ArrayList<String> eleve = new ArrayList<String>();
    String txt;
    private JLabel imageLabel;
    private JLabel etatCivilLabel;
    private JComboBox<String> etatCivilCombo;
    private JLabel nomLabel;
    private JTextField nomField;
    private JLabel prenomLabel;
    private JTextField prenomField;
    private JLabel anneeLabel;
    private JRadioButton annee1;
    private JRadioButton annee2;
    private ButtonGroup anneeGroup;
    private JLabel semestreLabel;
    private JRadioButton semestreA;
    private JRadioButton semestreP;
    private ButtonGroup semestreGroup;
    private JLabel preferencesLabel;
    private JCheckBox robotique;
    private JCheckBox jeuDeGo;
    private JCheckBox jeuEchec;
    private JCheckBox logicielsLibres;
    private JComboBox<String> level1;
    private JComboBox<String> level2;
    private JComboBox<String> level3;
    private JComboBox<String> level4;
    private JLabel commentaireLabel;
    private JTextArea commentaireArea;
    private JButton supprimerButton;
    private JButton modifierButton;
    private JButton ajouterButton;
    private Image img;
    JFrame f = new JFrame();

    private boolean acticoul = false;
    private JButton activcoul = new JButton("Activé couleur");
    private JButton desactcoul = new JButton("Désactivé couleur");

    private ArrayList<String> activite = new ArrayList<String>();

    public StudentClubSurvey() {
        try {
            for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        } finally {

            setTitle("Sondage Clubs Etudiant de LYON");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel mainPanel = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();

            // Image placeholder
            Image img = new ImageIcon("madame.png").getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
            imageLabel = new JLabel(new ImageIcon(img));
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridheight = 2;
            gbc.insets = new Insets(10, 10, 10, 10);
            mainPanel.add(imageLabel, gbc);

            // Etat civil
            etatCivilLabel = new JLabel("Etat civil:");
            gbc.gridx = 1;
            gbc.gridy = 0;
            gbc.gridheight = 1;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(etatCivilLabel, gbc);

            etatCivilCombo = new JComboBox<>(new String[]{"Mme", "Mr"});
            gbc.gridx = 2;
            gbc.gridy = 0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(etatCivilCombo, gbc);

            gbc.gridx = 3;
            mainPanel.add(activcoul);
            gbc.gridx = 4;
            mainPanel.add(desactcoul);

//            acticoul.addActionListener(new ActionListener {
//            
//            public void ActionPerformed(ActionEvent e){
//
//}
//        })
            activcoul.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    acticoul = true;
                }
            });
            desactcoul.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    acticoul = false;
                }
            });
            // Nom
            nomLabel = new JLabel("Nom:");
            gbc.gridx = 1;
            gbc.gridy = 1;
            gbc.fill = GridBagConstraints.NONE;
            mainPanel.add(nomLabel, gbc);

            nomField = new JTextField(10);
            gbc.gridx = 2;
            gbc.gridy = 1;
            gbc.gridwidth = 2;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(nomField, gbc);

            // Prénom
            prenomLabel = new JLabel("Prénom:");
            gbc.gridx = 4;
            gbc.gridy = 1;
            gbc.gridwidth = 1;
            gbc.fill = GridBagConstraints.NONE;
            mainPanel.add(prenomLabel, gbc);

            prenomField = new JTextField(10);
            gbc.gridx = 5;
            gbc.gridy = 1;
            gbc.gridwidth = 2;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(prenomField, gbc);

            // Année and Semestre
            anneeLabel = new JLabel("Année:");
            gbc.gridx = 1;
            gbc.gridy = 2;
            gbc.gridwidth = 1;
            mainPanel.add(anneeLabel, gbc);

            annee1 = new JRadioButton("1A");
            annee2 = new JRadioButton("2A");
            anneeGroup = new ButtonGroup();
            anneeGroup.add(annee1);
            anneeGroup.add(annee2);
            gbc.gridx = 2;
            gbc.gridy = 2;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.EAST;
            mainPanel.add(annee1, gbc);

            gbc.gridx = 3;
            gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(annee2, gbc);

            semestreLabel = new JLabel("Semestre:");
            gbc.gridx = 4;
            gbc.gridy = 2;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(semestreLabel, gbc);

            semestreA = new JRadioButton("s1");
            semestreP = new JRadioButton("s2");
            semestreGroup = new ButtonGroup();
            semestreGroup.add(semestreA);
            semestreGroup.add(semestreP);
            gbc.gridx = 5;
            gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(semestreA, gbc);

            gbc.gridx = 6;
            gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(semestreP, gbc);

            // Preferences
            preferencesLabel = new JLabel("Préférences:");
            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.gridwidth = 5;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(preferencesLabel, gbc);

            robotique = new JCheckBox("Robotique");
            gbc.gridx = 0;
            gbc.gridy = 4;
            gbc.gridwidth = 1;

            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(robotique, gbc);

            jeuDeGo = new JCheckBox("Jeu de Go");
            gbc.gridx = 1;
            gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(jeuDeGo, gbc);

            jeuEchec = new JCheckBox("Jeu Echec");
            gbc.gridx = 2;
            gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(jeuEchec, gbc);

            logicielsLibres = new JCheckBox("Logiciels libres");
            gbc.gridx = 3;
            gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.WEST;
            mainPanel.add(logicielsLibres, gbc);

            // Levels
            level1 = new JComboBox<>(new String[]{"débutant", "intermédiaire", "expert"});
            gbc.gridx = 0;
            gbc.gridy = 5;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(level1, gbc);

            level2 = new JComboBox<>(new String[]{"débutant", "intermédiaire", "expert"});
            gbc.gridx = 1;
            gbc.gridy = 5;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(level2, gbc);

            level3 = new JComboBox<>(new String[]{"débutant", "intermédiaire", "expert"});
            gbc.gridx = 2;
            gbc.gridy = 5;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(level3, gbc);

            level4 = new JComboBox<>(new String[]{"débutant", "intermédiaire", "expert"});
            gbc.gridx = 3;
            gbc.gridy = 5;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(level4, gbc);

            // Commentaire
            commentaireLabel = new JLabel("Commentaire:");
            gbc.gridx = 0;
            gbc.gridy = 6;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.gridwidth = 1;
            mainPanel.add(commentaireLabel, gbc);

            commentaireArea = new JTextArea(5, 20);
            JScrollPane scrollPane = new JScrollPane(commentaireArea);
            gbc.gridx = 0;
            gbc.gridy = 7;
            gbc.gridwidth = 6;
            gbc.fill = GridBagConstraints.BOTH;
            gbc.insets = new Insets(5, 5, 5, 5);
            mainPanel.add(scrollPane, gbc);

            // Buttons
            supprimerButton = new JButton("Supprimer");
            gbc.gridx = 1;
            gbc.gridy = 8;
            gbc.gridwidth = 1;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.CENTER;
            mainPanel.add(supprimerButton, gbc);

            modifierButton = new JButton("Modifier");
            gbc.gridx = 2;
            gbc.gridy = 8;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            mainPanel.add(modifierButton, gbc);

            ajouterButton = new JButton("Ajouter");
            gbc.gridx = 3;
            gbc.gridy = 8;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            mainPanel.add(ajouterButton, gbc);

            // Set the main panel as the content pane
            setContentPane(mainPanel);
            pack();
            Color couleur_b = ajouterButton.getBackground();
            f.getContentPane().add(mainPanel, BorderLayout.WEST);
            f.pack();
            f.setVisible(true);
            f.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    JOptionPane.showConfirmDialog(null, "Voulez vous vraiment fermer la page", "Fermeture", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            );
            etatCivilCombo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (etatCivilCombo.getSelectedItem().equals("Mr")) {
                        Image img = new ImageIcon("madame.png").getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
                        imageLabel.setIcon(new ImageIcon(img));

                    } else {
                        Image img = new ImageIcon("madame.png").getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
                        imageLabel.setIcon(new ImageIcon(img));

                    }
                }
            });
            ajouterButton.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {

                    JOptionPane.showConfirmDialog(null, valeur(), "Ajout individu", JOptionPane.PLAIN_MESSAGE);
                    eleve.add(valeur());
                    Etudiant etu = new Etudiant(valeur());


                }

                @Override
                public void mousePressed(MouseEvent e) {

                }

                @Override
                public void mouseReleased(MouseEvent e) {

                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    if (acticoul == true) {
                        ajouterButton.setText("Appuie");
                        ajouterButton.setBackground(Color.BLUE);
                    }

                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (acticoul == true) {
                        ajouterButton.setText("Ajouter");
                        ajouterButton.setBackground(couleur_b);
                        ajouterButton.setOpaque(true);
                    }
                }
            });
            supprimerButton.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    nomField.setText("");
                    prenomField.setText("");
                    commentaireArea.setText("");
                    anneeGroup.clearSelection();
                    semestreGroup.clearSelection();
                    robotique.setSelected(false);
                    logicielsLibres.setSelected(false);
                    jeuDeGo.setSelected(false);
                    jeuEchec.setSelected(false);
                }

                @Override
                public void mousePressed(MouseEvent e) {

                }

                @Override
                public void mouseReleased(MouseEvent e) {

                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    if (acticoul == true) {
                        supprimerButton.setText("Suppression");
                        supprimerButton.setBackground(Color.RED);
                    }

                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (acticoul == true) {
                        supprimerButton.setText("Supprimer");
                        supprimerButton.setBackground(couleur_b);
                        supprimerButton.setOpaque(true);

                    }

                }
            });
            modifierButton.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {

                }

                @Override
                public void mousePressed(MouseEvent e) {

                }

                @Override
                public void mouseReleased(MouseEvent e) {

                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    if (acticoul == true) {
                        modifierButton.setText("Modification");
                        modifierButton.setBackground(Color.YELLOW);
                    }

                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (acticoul == true) {
                        modifierButton.setText("Modifier");
                        modifierButton.setBackground(couleur_b);

                    }

                }
            });
            annee1.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    semestreA.setText("S1");
                    semestreA.setVisible(true);
                    semestreP.setText("S2");
                    semestreP.setVisible(true);
                }
            });
            annee2.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    semestreA.setText("S3");
                    semestreA.setVisible(true);
                    semestreP.setText("S4");
                    semestreP.setVisible(true);
                }
            });
        }
    }

    public String valeur() {
        activite.clear();
        if (robotique.isSelected() == true) {
            activite.add("robotique");
        }
        if (jeuDeGo.isSelected() == true) {
            activite.add("jeuDeGo");
        }
        if (jeuEchec.isSelected() == true) {
            activite.add("jeuEchec");
        }

        if (logicielsLibres.isSelected() == true) {
            activite.add("logicielsLibres");
        }

        String annee = annee1.isSelected() ? "1A" : annee2.isSelected() ? "2A" : "";
        String semestre = semestreA.isSelected() ? semestreA.getText() : semestreP.isSelected() ? semestreP.getText() : "";

        for (int i = 0; i < activite.size(); i++) {
            txt = "" + etatCivilCombo.getSelectedItem().toString() + " " + prenomField.getText() + " " + nomField.getText() + "est inscrit(e) en" + annee + "année en semestre "
                    + semestre + "et souhaiterait participer au club" + activite.get(i) + " .Autre information :" + commentaireArea.getText();
        }

        return txt;
    }

    public JLabel getImageLabel() {
        return imageLabel;
    }

    public void setImageLabel(JLabel imageLabel) {
        this.imageLabel = imageLabel;
    }

    public JLabel getEtatCivilLabel() {
        return etatCivilLabel;
    }

    public void setEtatCivilLabel(JLabel etatCivilLabel) {
        this.etatCivilLabel = etatCivilLabel;
    }

    public JComboBox<String> getEtatCivilCombo() {
        return etatCivilCombo;
    }

    public void setEtatCivilCombo(JComboBox<String> etatCivilCombo) {
        this.etatCivilCombo = etatCivilCombo;
    }

    public JLabel getNomLabel() {
        return nomLabel;
    }

    public void setNomLabel(JLabel nomLabel) {
        this.nomLabel = nomLabel;
    }

    public JTextField getNomField() {
        return nomField;
    }

    public void setNomField(JTextField nomField) {
        this.nomField = nomField;
    }

    public JLabel getPrenomLabel() {
        return prenomLabel;
    }

    public void setPrenomLabel(JLabel prenomLabel) {
        this.prenomLabel = prenomLabel;
    }

    public JTextField getPrenomField() {
        return prenomField;
    }

    public void setPrenomField(JTextField prenomField) {
        this.prenomField = prenomField;
    }

    public JLabel getAnneeLabel() {
        return anneeLabel;
    }

    public void setAnneeLabel(JLabel anneeLabel) {
        this.anneeLabel = anneeLabel;
    }

    public JRadioButton getAnnee1() {
        return annee1;
    }

    public void setAnnee1(JRadioButton annee1) {
        this.annee1 = annee1;
    }

    public JRadioButton getAnnee2() {
        return annee2;
    }

    public void setAnnee2(JRadioButton annee2) {
        this.annee2 = annee2;
    }

    public ButtonGroup getAnneeGroup() {
        return anneeGroup;
    }

    public void setAnneeGroup(ButtonGroup anneeGroup) {
        this.anneeGroup = anneeGroup;
    }

    public JLabel getSemestreLabel() {
        return semestreLabel;
    }

    public void setSemestreLabel(JLabel semestreLabel) {
        this.semestreLabel = semestreLabel;
    }

    public JRadioButton getSemestreA() {
        return semestreA;
    }

    public void setSemestreA(JRadioButton semestreA) {
        this.semestreA = semestreA;
    }

    public JRadioButton getSemestreP() {
        return semestreP;
    }

    public void setSemestreP(JRadioButton semestreP) {
        this.semestreP = semestreP;
    }

    public ButtonGroup getSemestreGroup() {
        return semestreGroup;
    }

    public void setSemestreGroup(ButtonGroup semestreGroup) {
        this.semestreGroup = semestreGroup;
    }

    public JLabel getPreferencesLabel() {
        return preferencesLabel;
    }

    public void setPreferencesLabel(JLabel preferencesLabel) {
        this.preferencesLabel = preferencesLabel;
    }

    public JCheckBox getRobotique() {
        return robotique;
    }

    public void setRobotique(JCheckBox robotique) {
        this.robotique = robotique;
    }

    public JCheckBox getJeuDeGo() {
        return jeuDeGo;
    }

    public void setJeuDeGo(JCheckBox jeuDeGo) {
        this.jeuDeGo = jeuDeGo;
    }

    public JCheckBox getJeuEchec() {
        return jeuEchec;
    }

    public void setJeuEchec(JCheckBox jeuEchec) {
        this.jeuEchec = jeuEchec;
    }

    public JCheckBox getLogicielsLibres() {
        return logicielsLibres;
    }

    public void setLogicielsLibres(JCheckBox logicielsLibres) {
        this.logicielsLibres = logicielsLibres;
    }

    public JComboBox<String> getLevel1() {
        return level1;
    }

    public void setLevel1(JComboBox<String> level1) {
        this.level1 = level1;
    }

    public JComboBox<String> getLevel2() {
        return level2;
    }

    public void setLevel2(JComboBox<String> level2) {
        this.level2 = level2;
    }

    public JComboBox<String> getLevel3() {
        return level3;
    }

    public void setLevel3(JComboBox<String> level3) {
        this.level3 = level3;
    }

    public JComboBox<String> getLevel4() {
        return level4;
    }

    public void setLevel4(JComboBox<String> level4) {
        this.level4 = level4;
    }

    public JLabel getCommentaireLabel() {
        return commentaireLabel;
    }

    public void setCommentaireLabel(JLabel commentaireLabel) {
        this.commentaireLabel = commentaireLabel;
    }

    public JTextArea getCommentaireArea() {
        return commentaireArea;
    }

    public void setCommentaireArea(JTextArea commentaireArea) {
        this.commentaireArea = commentaireArea;
    }

    public JButton getSupprimerButton() {
        return supprimerButton;
    }

    public void setSupprimerButton(JButton supprimerButton) {
        this.supprimerButton = supprimerButton;
    }

    public JButton getModifierButton() {
        return modifierButton;
    }

    public void setModifierButton(JButton modifierButton) {
        this.modifierButton = modifierButton;
    }

    public JButton getAjouterButton() {
        return ajouterButton;
    }

    public void setAjouterButton(JButton ajouterButton) {
        this.ajouterButton = ajouterButton;
    }

    public Image getImg() {
        return img;
    }

    public void setImg(Image img) {
        this.img = img;
    }

}
