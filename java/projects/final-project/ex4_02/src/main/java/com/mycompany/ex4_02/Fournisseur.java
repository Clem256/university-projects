/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex4_02;

/**
 *
 * @author User
 */
public class Fournisseur {
    private String nom;
    private String adresse;
    private String nomSociete; 

    
    public Fournisseur(String nom, String adresse, String nomSociete) {
        this.nom = nom;
        this.adresse = adresse;
        this.nomSociete = nomSociete;
    }
    
    public Fournisseur(String nom, String adresse) {
        this.nom = nom;
        this.adresse = adresse;
        this.nomSociete = null; 
    }
    
    public Fournisseur(String nom) {
        this.nom = nom;
        this.adresse = null;
        this.nomSociete = null; 
    }

    public String getNomSociete() {
        return nomSociete;
    }

    public void setNomSociete(String nomSociete) {
        this.nomSociete = nomSociete;
    }
 
    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getSociete() {
        return nomSociete;
    }
    
}