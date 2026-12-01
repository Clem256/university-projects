/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package neige;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Neige {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Integer> test = new ArrayList<Integer>();
        test.add(1);
        test.add(2);
        test.add(3);
        for (int i = 0 ; i < test.size() ; ++i){
            System.out.println(test.get(i));
        }
        //A décommenter pour la question 4
        Ski s=new Ski("S034",180,"Rossignol");
        Chaussure c=new Chaussure("C45",42);
        Luge l=new Luge("L233",1);

        //A decommenter pour la question 6
        System.out.println(s);
        System.out.println(c);
        System.out.println(l);
        //A decommenter pour la question 10
//        AgenceLocation agence=new AgenceLocation();
//        agence.ajouterMateriel(new Skis("S124",170,"Rossignol"));
//        agence.ajouterMateriel(new Skis("S132",170,"Atomic"));
//        agence.ajouterMateriel(new Skis("S245",180,"Decathlon"));
//        agence.ajouterMateriel(new Chaussures("C3456",43));
//        agence.ajouterMateriel(new Chaussures("C124",44));
//        agence.ajouterMateriel(new Luge("L123",2));
//        agence.ajouterMateriel(new Luge("L234",1));
//        agence.ajouterMateriel(new Luge("L777",1));
//        agence.ajouterMateriel(new Luge("L777",2)); //doit être ignorée
        //A decommenter pour question 11
//        agence.consulterFiche("L123");
//        agence.consulterFiche("S132");
//        agence.consulterFiche("S321"); // ne fait rien
        //A decommenter pour question 12
//        agence.louerLuge(2);
//        agence.louerLuge(2);//pas possible normalement car plus de luges dispo
        //A decommenter pour question 13
//        agence.louerSkisChaussures(170,43);
//        agence.louerSkisChaussures(170,43);//plus de combi disponible
        //A decommenter pour question 14
//        agence.rendreMateriel("L123");
//        agence.louerLuge(2); //doit afficher la luge L123
        //A decommenter pour question 15
//        System.out.println(agence.getMoney());
    }

}
