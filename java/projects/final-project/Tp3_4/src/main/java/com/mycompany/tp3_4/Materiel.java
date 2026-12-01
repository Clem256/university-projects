/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3_4;

/**
 *
 * @author User
 */
public abstract class Materiel {
    private String reference;
    private boolean disponibilite;
    public Materiel(String reference,boolean disponibilite){
        this.reference = reference;
        this.disponibilite = disponibilite ;
    } 
    public Materiel(String reference){
        this.reference = reference;
        this.disponibilite = true ;
    } 
    

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public boolean getDisponibilite() {
        return disponibilite;
    }

    public void setDisponibilite(boolean disponibilite) {
        this.disponibilite = disponibilite;
    }
    public String toString() {
        String texte = "";
        String temp = " ";
        texte = texte + "Ref : " + reference + "\n" + "Disponibilité :"; 
        if (disponibilite == true) {
            temp = "Oui";
            texte = texte + temp;
        }
        else {
            temp = "Non";
            texte = texte + temp;
        }
        return texte;
}
    public boolean equals(Object o){
        if (o instanceof Materiel){
            Materiel m = (Materiel)o;
            return this.reference.equals(m.reference);
        }
        return false;
    }
    public abstract double getPrixJournee();
  
}

