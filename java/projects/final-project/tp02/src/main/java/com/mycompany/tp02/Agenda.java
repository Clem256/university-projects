/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp02;

import java.util.Arrays;

/**
 *
 * @author User
 */
public class Agenda {
    int taille = 0;
    int[] tab = new int[taille];
    Evenement[] tabE = new Evenement[taille];
    void ajouterEvenement(Evenement ev){
        if (tabE == null){
            taille = 2;
            tabE[0] = ev;
        }
        else {
            taille = taille*2;
            for (int i=0; i<taille; ++i){
                tabE[i]=ev;
            }
        }
    }
    boolean supprimerEvenement(Evenement ev){
        for (int i = 0; i < taille; i++) {
            if (tabE[i].estEgale(ev)) {
                tabE[i] = null; //supression
                return true; 
            }
        }
        return false; 
    }
    public String toString(){
            return Arrays.toString(this.tabE) + "\n" ;
        }
     public void triDate() {
        for (int i = 0; i < taille - 1; i++) {
            for (int j = 0; j < taille - i - 1; j++) {
                if (tabE[j] == null && tabE[j + 1] != null) {
                    Evenement temp = tabE[j];
                    tabE[j] = tabE[j + 1];
                    tabE[j + 1] = temp;
                }
            }
        }
    }
}

    

