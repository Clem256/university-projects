/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex4_02;
import java.util.Date;

/**
 *
 * @author User
 */
class Commande {
    private int cpt = 0;
    private int references;
    private String client;
    private String[] L_objet;
    private int nbObj;
    private Date dateVente;
    private double montant;

    public Commande(String client, Date dateVente, double montant, int capaciteObjets) {
        this.references = cpt + 1;
        this.client = client;
        this.L_objet = new String[capaciteObjets];
        this.nbObj = 0; //definit le nombre d'objet
        this.dateVente = dateVente;
        this.montant = montant;
    }

    public Commande() {
        
    }

    public int getReference() {
        return references;
    }

    public String getClient() {
        return client;
    }

    public String[] getObjets() {
        return L_objet;
    }

    public Date getDateDeVente() {
        return dateVente;
    }

    public double getMontant() {
        return montant;
    }

    public void ajouterObjet(String objet) {
        if (nbObj < L_objet.length) {
            L_objet[nbObj++] = objet;
        } else {
            System.out.println("Trop d'objet");
        }
    }

    public String[] recupererObjets() {
        return L_objet;
    }

    @Override
    public String toString() {
        String objet = "";
        for (int i = 0; i < nbObj; i++) {
            objet =objet +  L_objet[i];
            if (i < nbObj - 1) {
                objet = objet + ", ";
        }
    }
        return null;
}
    //q7
    public Commande creer_commande(String client, Date dateVente, double montant, int capaciteObjets) { //le _ entre le creer et commande disparait ou est présent mais il est bien présent
        Commande Cc = new Commande(client, dateVente, montant, capaciteObjets);
        return Cc;
    }
    
}

   

