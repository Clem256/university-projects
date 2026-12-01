package Grille;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/**
 *
 * @author Clement Montagnon
 */
public class VisuGrille extends JComponent {

    private int ligne;
    private int colonne;
    private String regle;
    private Grille grille;
    private int taille = 50;
    private int x;
    private int y;
    private int colonneClic;
    private int ligneClic;

    private int[][] coloration;
    private int cpt;
    private int nb_case;
    private JOptionPane opt = new JOptionPane();
    private boolean blancAdj;

    public VisuGrille() {

    }

    public VisuGrille(String regle, int nb_ligne, int nb_coll) {
        this.ligne = nb_ligne;
        this.colonne = nb_coll;
        if (regle != null) {
            this.regle = regle;
        } else {
            this.regle = "";
        }
        this.grille = new Grille(regle, nb_ligne, nb_coll);
        coloration = new int[ligne][colonne];


        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                x = e.getX();
                y = e.getY();
                colonneClic = x / taille;
                ligneClic = y / taille;

                if (coloration[ligneClic][colonneClic] == 1) {
                    coloration[ligneClic][colonneClic] = 0;
                } else {
                    if (getRegle().equals("regle1")) {
                        regle1();
                    } else if (getRegle().equals("regle2")) {
                        regle2();
                    }
                    else if(getRegle().equals("regle3")) {
                        regle3();
                    }
                    else if (getRegle().equals("regle4")){
                        regle4();
                    }

                }


                repaint();
                cpt = 0;
                for (int i = 0; i < ligne; i++) {
                    for (int j = 0; j < colonne; j++) {
                        if (coloration[i][j] == 1) {
                            cpt = cpt + 1;
                        }
                    }
                }
                if (cpt == ligne * colonne) {
                    opt.showMessageDialog(null, "Vous avez gagner félicitation", "Victoire", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();

        for (int i = 0; i < ligne; i++) {
            for (int j = 0; j < colonne; j++) {
                if (coloration[i][j] == 1) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.BLACK);
                }
                g.fillRect(j * taille, i * taille, taille, taille);
            }
        }

        g.setColor(Color.BLUE);
        for (int i = 0; i < colonne; i++) {
            g.drawLine(i * taille, 0, i * taille, height);
        }
        for (int i = 0; i < ligne; i++) {
            g.drawLine(0, i * taille, width, i * taille);
        }


    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(colonne * 50, ligne * 50);
    }

    public void setLigne(int ligne) {
        this.ligne = ligne;
        coloration = new int[ligne][colonne];
        revalidate();
        repaint();
    }

    public void setColonne(int colonne) {
        this.colonne = colonne;
        coloration = new int[ligne][colonne];
        revalidate();
        repaint();
    }

    public String getRegle() {
        return regle;
    }

    public void setRegle(String regle) {
        this.regle = regle;
    }


    public void resetGrille() {
        grille.resetGrille();
        repaint();
    }

    public void regle1() {

        if (coloration[ligneClic][colonneClic] == 1) {
            coloration[ligneClic][colonneClic] = 0;
        } else {
            coloration[ligneClic][colonneClic] = 1;
        }

        if (ligneClic > 0) {
            if (coloration[ligneClic - 1][colonneClic] == 1) {
                coloration[ligneClic - 1][colonneClic] = 0;
            } else {
                coloration[ligneClic - 1][colonneClic] = 1;
            }
        }

        if (ligneClic < ligne - 1) {
            if (coloration[ligneClic + 1][colonneClic] == 1) {
                coloration[ligneClic + 1][colonneClic] = 0;
            } else {
                coloration[ligneClic + 1][colonneClic] = 1;
            }
        }

        if (colonneClic > 0) {
            if (coloration[ligneClic][colonneClic - 1] == 1) {
                coloration[ligneClic][colonneClic - 1] = 0;
            } else {
                coloration[ligneClic][colonneClic - 1] = 1;
            }
        }

        if (colonneClic < colonne - 1) {
            if (coloration[ligneClic][colonneClic + 1] == 1) {
                coloration[ligneClic][colonneClic + 1] = 0;
            } else {
                coloration[ligneClic][colonneClic + 1] = 1;
            }

        }


    }

    public void regle2() {

        if (ligneClic > 0) {
            if (coloration[ligneClic - 1][colonneClic] == 1) {
                coloration[ligneClic - 1][colonneClic] = 0;

            } else {
                coloration[ligneClic - 1][colonneClic] = 1;
            }
        }

        if (ligneClic < ligne - 1) {
            if (coloration[ligneClic + 1][colonneClic] == 1) {
                coloration[ligneClic + 1][colonneClic] = 0;
            } else {
                coloration[ligneClic + 1][colonneClic] = 1;
            }
        }

        if (colonneClic > 0) {
            if (coloration[ligneClic][colonneClic - 1] == 1) {
                coloration[ligneClic][colonneClic - 1] = 0;
            } else {
                coloration[ligneClic][colonneClic - 1] = 1;
            }
        }

        if (colonneClic < colonne - 1) {
            if (coloration[ligneClic][colonneClic + 1] == 1) {
                coloration[ligneClic][colonneClic + 1] = 0;
            } else {
                coloration[ligneClic][colonneClic + 1] = 1;
            }
        }
    }
    public void regle3() {
        if (coloration[ligneClic][colonneClic] == 1) {
            coloration[ligneClic][colonneClic] = 0;

        } else {
            coloration[ligneClic][colonneClic] = 1;
        }

        for (int j = 0; j < colonne; j++) {
            if (coloration[ligneClic][j] == 1) {
                coloration[ligneClic][j] = 0;
            } else {
                coloration[ligneClic][j] = 1;
            }
        }
        for (int i = 0; i < ligne; i++) {
            if (coloration[i][colonneClic] == 1) {
                coloration[i][colonneClic] = 0;
            } else {
                coloration[i][colonneClic] = 1;
            }

        }

    }
    public void regle4() {
        for (int j = 0; j < colonne; j++) {
            if (coloration[ligneClic][j] == 1) {
                coloration[ligneClic][j] = 0;
            } else {
                coloration[ligneClic][j] = 1;
            }
        }
        for (int i = 0; i < ligne; i++) {
            if (coloration[i][colonneClic] == 1) {
                coloration[i][colonneClic] = 0;
            } else {
                coloration[i][colonneClic] = 1;
            }

        }

    }
}