/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex602;

import java.util.HashMap;

/**
 *
 * @author User
 */
public class Ex602 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        //q1
        HashMap<String, Double> notes = new HashMap<>() ;
        notes.put("Algo", 12.8);
        notes.put("Java", 5.4);
        notes.put("SDD", 14.6);
        System.out.println(notes);
        //q2
        System.out.println("Taille :" + notes.size());
    }
}
