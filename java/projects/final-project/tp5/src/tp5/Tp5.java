/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5;

import java.io.*;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Tp5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        commune c = new commune(01, "Dareizé", "69490");
        System.out.println(c);

        //q5
        System.out.println(compteCommunes("villes.csv"));
        System.out.println(chargerCommunes("villes.csv"));
       
    }

    public static int compteCommunes(String nom_fichier) {

        try {
            int cpt = 0;
            // Le fichier d'entrée
            FileInputStream file = new FileInputStream(nom_fichier);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                cpt = cpt + 1;
                scanner.nextLine();
            }
            scanner.close();
            return cpt;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }

    }

    //q6
    public static commune[] chargerCommunes(String nom_fichier) {
        commune[] tab = new commune[compteCommunes(nom_fichier)];
          try {
            // Le fichier d'entrée
            FileInputStream file = new FileInputStream(nom_fichier);
            Scanner scanner = new Scanner(file);
            int i = 0;
            while (scanner.hasNextLine()) {
                String ligne = scanner.nextLine();;
                String[] tokens = ligne.split(";");
                commune c = new commune(Integer.parseInt(tokens[0]),tokens[1],tokens[2]);
                tab[i] = c;
                i++;
            }
            scanner.close();
            
        } catch (Exception e) {
              System.out.println(e.getMessage());
      
        }
        return tab;
}
        public static void afficherTableau(commune[] tab, int k){
            for (int i = 0; i < k ; i++){
                System.out.println(tab[i]);
            }
        }
        public static void rechercheCP(commune[] tab, String nomVille){
            int i = 0;
            while(i<tab.length){
                if (tab[i].getNom().equals(nomVille)){
                    System.out.println(tab[i].getCode_postal());
                    return;
                }
                else{
                    System.out.println("Erreur");
                }
            }
            
        }
}
