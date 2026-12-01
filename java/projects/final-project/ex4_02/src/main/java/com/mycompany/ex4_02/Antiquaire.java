/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex4_02;

/**
 *
 * @author User
 */
public class Antiquaire {
     private Fournisseur fournisseur;
    public void setFournisseur(Fournisseur fournisseur) {
        this.fournisseur = fournisseur;
    }
    @Override
    public String toString() {
        String texte = "";

        if (fournisseur != null) {
            texte = texte +  "Information fournisseur:\n";
            texte = texte + "Nom: " + fournisseur.getNom() + "\n";
            texte = texte + "Adresse: " + fournisseur.getAdresse() + "\n";
           

            if (fournisseur.getSociete() != null) {
                texte = texte + "Nom société: " + fournisseur.getSociete() ;
            }
        } else {
            texte = texte + "Pas de fournisseur\n";
        }
        texte = texte + "\n";
        return texte;
    }
}


