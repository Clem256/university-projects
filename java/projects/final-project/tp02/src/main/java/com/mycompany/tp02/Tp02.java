/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp02;

/**
 *
 * @author User
 */
public class Tp02 {

     public static void main(String[] args) {
        //on crée des évènements
        Evenement e1=new Evenement("Repas resto",1,2,2023, 12, 0);
        Evenement e2=new Evenement("Cours Algo",5,9,2022, 13, 45);
        Evenement e3=new Evenement("Cours Java",31,1,2023, 13, 45);
        Evenement e4=new Evenement("Cours Maths",5,9,2022, 8,30);
        Evenement e5=new Evenement("Match",1,4,2023, 20,30);

        Agenda agenda=new Agenda();
        agenda.ajouterEvenement(e1);
         System.out.println("Test1");
        agenda.ajouterEvenement(e2);
         System.out.println("Test2");
        agenda.ajouterEvenement(e3);
         System.out.println("Test3");
        agenda.ajouterEvenement(e4);
         System.out.println("Test4");

        System.out.println(agenda);
         System.out.println("Test5");
        agenda.triDate();
         System.out.println("Test6");
        System.out.println(agenda);
         System.out.println("Test7");
        agenda.supprimerEvenement(e2);
        System.out.println(agenda);
         System.out.println("Test8");
        agenda.ajouterEvenement(e5);
        System.out.println(agenda);
         System.out.println("Test9");
        agenda.triDate();
        System.out.println(agenda);
         System.out.println("Test10");
    }
}

