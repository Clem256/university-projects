package packModele;

import packVue.VueListe;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class Promotion implements Observable{
    String[] data;
    List<Etudiant> etudiants = new ArrayList<>();
    private List<Observateur> observateurs = new ArrayList<>();
    List<String> listeBac = new ArrayList<>();
    public Promotion() {

    }
    public void ajout(Etudiant etudiant) {
        if (etudiant != null) {
            if (NumUnique(etudiant.getNumero())) {
                System.out.println("Etudiant ajouter: " + etudiant);
                etudiants.add(etudiant);
                notifyObservateurs();
            } else {
                JOptionPane.showMessageDialog(null, "Numéro d'étudiant existant", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.err.println("Etudiant null");
        }
    }
    public boolean NumUnique(int numero) {
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getNumero() == numero) {
                return false;
            }
        }
        return true;
    }

    public void supprimer(JList<Etudiant> liste, List<Etudiant> etudiants, VueListe vueListe) {
        int index = liste.getSelectedIndex();
        if (index != -1) {
            etudiants.remove(index);
            vueListe.remplissageListe(etudiants);
            notifyObservateurs();
        }
    }

    public Etudiant recherche(String valeur) {
        for (Etudiant etudiant : etudiants) {
            if (valeur.equals(String.valueOf(etudiant.getNumero())) || valeur.equals(etudiant.getNom()) || valeur.equals(etudiant.getPrenom())) {
                System.out.println("Ok");
                return etudiant;
            }
        }
        System.out.println("pas ok");
        return null;
    }

    public void loadFileCSV() {
        File file = new File("data/promoBUT.csv");
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                data = scanner.nextLine().split(";");
                int numero = Integer.parseInt(data[0]);
                String nom = data[1];
                String prenom = data[2];
                int department = Integer.parseInt(data[3]);
                String bac = data[4];
                listeBac.add(bac);
                System.out.println(numero + "," + nom + "," + prenom + "," + department + "," + bac);
                Etudiant etu = new Etudiant(numero, prenom, nom, bac, department);
                etudiants.add(etu);
            }
            scanner.close();
            notifyObservateurs();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public List<Etudiant> getEtudiants() {
        return etudiants;
    }
    public void notifyObservateurs() {
        for (Observateur observateur : observateurs) {
            observateur.update();
        }
    }

    public void addObserveur(Observateur observateur) {
        observateurs.add(observateur);
    }
    public void supprObserveur(Observateur observateur) {
        observateurs.remove(observateur);
    }
    public Map<String, Integer> CompteDepartement() {
        Map<String, Integer> CompteDep = new HashMap<>();
        for (Etudiant etudiant : etudiants) {
            String department = String.valueOf(etudiant.getDepartement());
            Integer count = CompteDep.get(department);
            if (count == null) {
                CompteDep.put(department, 1);
            } else {
                CompteDep.put(department, count + 1);
            }
        }
        return CompteDep;
    }



    public Map<String, Integer> CompteBac() {
        Map<String, Integer> compteBac = new HashMap<>();
        for (Etudiant etudiant : etudiants) {
            String bac = etudiant.getBac();
            if (bac != null && !bac.isEmpty()) {
                switch (bac.toLowerCase()) {
                    case "general":
                    case "général":
                    case "g":
                        bac = "G";
                        break;
                    case "t":
                    case "techno":
                    case "technologique":
                        bac = "T";
                        break;
                    case "pro":
                    case "professionnel":
                        bac = "Pro";
                        break;
                    default:
                        bac = "Autres";
                        break;
                }

                Integer count = compteBac.get(bac);
                if (count == null) {
                    compteBac.put(bac, 1);
                } else {
                    compteBac.put(bac, count + 1);
                }
            }
        }
        return compteBac;
    }
}