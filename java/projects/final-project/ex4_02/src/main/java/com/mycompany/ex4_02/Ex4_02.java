// Auteur : Clement , William
package com.mycompany.ex4_02;

import java.util.Date;

public class Ex4_02 {

    public static void main(String[] args) {
        // q6 a
        Fournisseur f1 = new Fournisseur("Pierre Kiroule", "123 Rue des Roulotte", "Reugot");
        Fournisseur f2 = new Fournisseur("Jean Bon", "123 Rue des cochons");
        Antiquaire antiquaire = new Antiquaire();
        Antiquaire antiquaire1 = new Antiquaire();
        antiquaire.setFournisseur(f1);
        antiquaire1.setFournisseur(f2);
        // q6 b
         Fournisseur fournisseur = new Fournisseur("Pierre Kiroule");
        Objet objet = new Objet();
        objet.setNom("Mobylette");
        objet.setDescription("Sans guidon");
        objet.setPrixAchat(200.0);
        objet.setPrixVente(500.0);
        objet.setFournisseur(fournisseur);
  
        Objet objet1 = new Objet();
        objet1.setNom("Canape");
        objet1.setPrixAchat(0.0);
        objet1.setPrixVente(80.0);
       
        Fournisseur fournisseur1 = new Fournisseur("Jean Bon");
        Objet objet2 = new Objet();  
        objet2.setNom("Paire de skis");  
        objet2.setDescription("Matière : Bois");  
        objet2.setPrixAchat(50.0);
        objet2.setPrixVente(100.0);
        objet2.setFournisseur(fournisseur1);

        // q6 c
        Clients c = new Clients();
        c.setPrenom("Tom");
        c.setNom("Desavoie");
        c.setAdresse("27 Av. de la Font Couverte");
        c.setNumero(6727172);  
        c.setEmail("tom.desavoie@gmail.com");
       // q8
        Commande NouvelleCommande = new Commande();
        Commande commande = NouvelleCommande.creer_commande("Tom Desavoie", new Date(), 600.0, 2); //2 en dernier pour donner le nombre objet
        commande.ajouterObjet("Ski");
        commande.ajouterObjet("Mobylette");
        System.out.println("Référence: " + commande.getReference());
        System.out.println("Client: " + commande.getClient());
        System.out.println("Objets: " + arrayToString(commande.getObjets()));
        System.out.println("Date de Vente: " + commande.getDateDeVente());
        System.out.println("Montant: " + commande.getMontant());
        System.out.print("Fournisseur Ski : ");
        // affichage pour le/les fournisseurs
        if ("Paire de skis".equals(objet2.getNom())) {
            System.out.println("Jean Bon , 123 Rue des cochons");
        }


        if ("Mobylette".equals(objet.getNom())) {
            System.out.print("Fournisseur Mobylette : ");
            System.out.println("Pierre Kiroule , 123 Rue des Roulotte, Reugot");
        }
        }
    
    private static String arrayToString(String[] array) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            result.append(array[i]);
            if (i < array.length - 1) {
                result.append(", ");
            }
        }
        return result.toString();
    }
    public static Date today() {
        Date d = new Date();
        return d;
    }
}
