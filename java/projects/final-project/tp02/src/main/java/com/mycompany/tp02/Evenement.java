/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp02;

/**
 *
 * @author User
 */
public class Evenement{
        private String nom;
        private MaDate date;
        private Horaire h;
        public Evenement(String nom,int jour,int mois,int annee,int heure,int minute){
            this.nom =nom;
            MaDate date = new MaDate(jour,mois,annee);
            Horaire h = new Horaire(heure,minute);
        }
        public String getnom(){
            return nom;
        }
        public MaDate getDate(){
            return this.date;
        }
        public Horaire gethoraire(){
            return this.h;
        }
        public String toString(){
            return this.nom + "," + this.date.toString() +","+ this.h.toString();
        }
        public boolean estEgale(Evenement ev){
        return this.nom.compareTo(ev.nom)==0 && this.date.estEgale(ev.date) && this.h.estEgal(ev.h);
    }
}