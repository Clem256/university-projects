/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex601;

import java.awt.Container;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Ex601 {

    public static void main(String[] args) {
        Note n1 = new Note();
        n1.setNom("Java");
        n1.setValeur(10.3);
        ArrayList<Note> list = new ArrayList<>() ;
        list.add(n1);
        Note n2 = new Note();
        n2.setNom("Java");
        n2.setValeur(5.4);
        list.add(n2);
        Note n3 = new Note();
        n3.setNom("SDD");
        n3.setValeur(14.6);
        list.add(n3);
        Note n4 = new Note();
        n4.setNom("SDD");
        n4.setValeur(9.1);
        list.add(n4);
        Note n5 = new Note();
        n5.setNom("Java");
        n5.setValeur(19.2);
        list.add(0,n5); //met la valeur n5 en position 0
        
        //q5
        System.out.println(list);
        for (Note i : list) {
            System.out.println(i);
        }
        //q6
        System.out.println(list.contains(n1));
        Note n6 = new Note();
        n6.setNom("SDD");
        n6.setValeur(14.6);
        list.add(n6);
        System.out.println(list.contains(n6));
    }
}
