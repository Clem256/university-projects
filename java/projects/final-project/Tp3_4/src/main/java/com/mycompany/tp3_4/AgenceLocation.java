/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3_4;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class AgenceLocation {
    private ArrayList<Materiel> Liste_m = new ArrayList<>();
    
    public boolean ajouterMateriel(Materiel m){
        for(int i = 0;i<Liste_m.size();i++){
            if(Liste_m.get(i).equals(m)){
                return false;
            }
        }
        Liste_m.add(m);
        return true;
    }

    public ArrayList getListe_m() {
        return Liste_m;
    }

    public void setListe_m(ArrayList Liste_m) {
        this.Liste_m = Liste_m;
    }

    public void consulterFiche(String reference){
        String texte = " ";
        for(int i = 0;i<Liste_m.size();i++){
            if(Liste_m.get(i).getReference().equals(reference)){
                System.out.println("Fiche : "+(Luge)Liste_m.get(i));
            }
    }
        
    
}
    //      if (o instanceof Materiel){
//            Materiel m = (Materiel)o;
        public void LouerLuge(int nbPlace){
            for (int i=0;i < Liste_m.size();i++){
                if (Liste_m.get(i) instanceof Luge){
                    Luge lu = (Luge)Liste_m.get(i);
                    if (lu.getDisponibilite() && (lu.getNbPlace()==nbPlace)){
                        System.out.println(lu);
                        System.out.println("Prix journalier : "+ lu.getPrixJournee());
                        lu.setDisponibilite(false);
                        return;
                    }
                }
            }
            System.out.println("Aucune luge corret n'est dispo");
        }
}
