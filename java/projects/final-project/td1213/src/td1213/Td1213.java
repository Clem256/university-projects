/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package td1213;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Td1213 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 CompteBancaire compte = new CompteBancaire("FR1234567890", 5000);

        try {

            compte.ajouterOperation(1000, 12, 4, 2024); 
            compte.ajouterOperation(-200, 15, 4, 2024); 
            compte.ajouterOperation(-300, 20, 4, 2024); 
            compte.ajouterOperation(700, 25, 4, 2024); 
            int val = 0;
            System.out.println("Bonjour et bienvenue , gentil capitaliste ");
            System.out.println("Choissisez parmi les options suivantes : ");
            System.out.println("1 -  afficher le solde du compte");
            System.out.println("2 -  ajouter une opération");
            System.out.println("3 - calculer une moyenne mensuelle");
            System.out.println("4 - afficher la liste des opérations");
            System.out.println("5 - quitter le menu et etre radin");
            switch(val){
                case 1:
                
                case 2:
                    
                case 3:
                    
                case 4:
                    
                case 5:
            }
        } catch (MontantException | DateException e) {
            System.out.println("Erreur : " + e.getMessage());
            
        }
    }
    
}
