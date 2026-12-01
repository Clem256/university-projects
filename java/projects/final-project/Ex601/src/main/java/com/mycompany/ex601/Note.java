/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex601;

/**
 *
 * @author User
 */
/**
 *
 * @author User
 */
public class Note {
    private String nom;
    private double Valeur;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getValeur() {
        return Valeur;
    }

    public void setValeur(double Valeur) {
        this.Valeur = Valeur;
    }
    public String toString(){
        String texte = " ";
        texte = texte + "Nom :" + nom + " ";
        texte = texte + "Valeur :" + Valeur;
        return texte;
    }
    //q6 b et c
    public boolean equals(Object obj){
        if(obj instanceof Note){
            return this.Valeur==((Note)obj).Valeur && this.nom==((Note)obj).nom;
        }
        else {
            return false;
        }
    }
}
