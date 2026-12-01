/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3_4;

/**
 *
 * @author User
 */
public class Chaussures extends Materiel{
    private int pointure;
    public Chaussures(int pointure,String reference){
        super(reference);
        this.pointure = pointure;
    }

    public int getPointure() {
        return pointure;
    }

    public void setPointure(int pointure) {
        this.pointure = pointure;
    }
     public String toString() {
        String texte = "";
        texte = texte + "Chaussure" + "\n" + "Pointure :" + pointure + "\n" + super.toString(); 
        return texte;
}

    @Override
    public double getPrixJournee() {
        int prix;
        prix = 12;
        return prix;
    }
}
