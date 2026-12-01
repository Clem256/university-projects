import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BeautifulSwingGUI extends JFrame {

    public BeautifulSwingGUI() {
        // Configuration de la fenêtre principale
        setTitle("Belle Interface avec Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null); // Centrer la fenêtre à l'écran

        // Création du conteneur principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10)); // Bordure avec espacement
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Marges

        // Titre de l'application
        JLabel titleLabel = new JLabel("Bienvenue sur l'application Swing");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Création du formulaire
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10)); // Grille 3x2 avec espacement
        JLabel nameLabel = new JLabel("Nom :");
        JTextField nameField = new JTextField();
        JLabel emailLabel = new JLabel("Email :");
        JTextField emailField = new JTextField();

        JButton submitButton = new JButton("Soumettre");
        submitButton.setBackground(new Color(76, 175, 80)); // Couleur verte
        submitButton.setForeground(Color.WHITE); // Texte en blanc
        submitButton.setFocusPainted(false);

        // Ajout des composants au formulaire
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(new JLabel()); // Espace vide
        formPanel.add(submitButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Action du bouton
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();
                JOptionPane.showMessageDialog(
                        BeautifulSwingGUI.this,
                        "Nom : " + name + "\nEmail : " + email,
                        "Informations saisies",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Ajouter le panneau principal à la fenêtre
        add(mainPanel);
    }

    public static void main(String[] args) {
        // Lancer l'application
        SwingUtilities.invokeLater(() -> {
            BeautifulSwingGUI app = new BeautifulSwingGUI();
            app.setVisible(true);
        });
    }
}
