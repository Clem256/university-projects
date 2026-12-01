/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex4_02;

/**
 *
 * @author User
 */

public class Objet {
    private String Nom;
    private String Description;
    private double prix_achat;
    private double prix_vente;

    private Fournisseur fournisseur;

    public void setFournisseur(Fournisseur fournisseur) {
        this.fournisseur = fournisseur;
    }

   
    public void setNom(String nom) {
        this.Nom = nom;
    }
     public void setDescription(String description) {
        this.Description = description;
    }


     public void setPrixVente(double prixVente) {
        this.prix_vente = prixVente;
    }
     public void setPrixAchat(double prixAchat) {
        this.prix_achat = prixAchat;
    }
    public String getDescription() {
        return Description;
    }

   
    public double getPrixAchat() {
        return prix_achat;
    }

    

    public double getPrixVente() {
        return prix_vente;
    }
     public String getNom() {
        return Nom;
    }
      @Override
    public String toString() {
        return "Objet ==> " + "Nom=" + Nom + ", Description= " + Description + ", prix_achat=" + prix_achat +", prix_vente=" + prix_vente +", fournisseur=" + fournisseur ;
    }

    
   }

