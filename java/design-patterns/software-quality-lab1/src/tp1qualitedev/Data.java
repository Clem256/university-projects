/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp1qualitedev;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author User
 */
public class Data {

    ArrayList<Passager> ListePass = new ArrayList<Passager>();
    private String Passag;
    private int age;
    private int sexe;
    private int classe;
    private int survivant;
    private double nbH = 0.0;
    private double nbF = 0.0;
    private double crewVivant = 0.0;
    private double crewMort = 0.0;
    private double premierVivant = 0.0;
    private double premierMort = 0.0;
    private double SecondVivant = 0.0;
    private double SecondMort = 0.0;
    private double TroisiemeVivant = 0.0;
    private double TroisiemeMort = 0.0;
    private double popCrew = 0.0;
    private double popPremier = 0.0;
    private double popSecond = 0.0;
    private double popTroisieme = 0.0;
    public Data() throws FileNotFoundException {
        Scanner sc = new Scanner(new File("./titanic.dbf"));
        if (sc != null) {
            System.out.println("Test 1");
            lectureval(sc);
        } else {
            System.out.println("panik ,erreur");
        }
    }

    public void lectureval(Scanner sc) {
        if (sc.hasNext()) {
            System.out.println("Test 2");
            for (int i = 0; i < 5; i++) {
                sc.nextLine();
            }
            while (sc.hasNext()) {
                Passag = sc.next();
                classe = sc.nextInt();
                age = sc.nextInt();
                sexe = sc.nextInt();
                survivant = sc.nextInt();
                System.out.print(" " + Passag);
                System.out.print(" " + classe);

                System.out.print(" " + age);

                System.out.print(" " + sexe);
                System.out.println(survivant);

                ListePass.add(new Passager(Passag, classe, age, sexe, survivant));
                if (sexe == 0) {
                    nbF += 1.0;
                } else {
                    nbH += 1.0;
                }
                if (classe == 0) {
                    popCrew += 1;
                    if (survivant == 0) {
                        crewMort += 1.0;
                    } else {
                        crewVivant += 1.0;
                    }

                }
                if (classe == 1) {
                    popPremier +=1;
                    if (survivant == 0) {
                        premierMort += 1.0;
                    } else {
                        premierVivant += 1.0;
                    }

                }
                if (classe == 2) {
                    popSecond +=1;
                    if (survivant == 0) {
                        SecondMort += 1.0;
                    } else {
                        SecondVivant += 1.0;
                    }

                }
                if (classe == 3) {
                    popTroisieme +=1;
                    if (survivant == 0) {
                        TroisiemeMort += 1.0;
                    } else {
                        TroisiemeVivant += 1.0;
                    }

                }
                
            }

        } else {
            System.out.println("Pannnnniiiiikkkkkk");
        }

    }

    public double getPopCrew() {
        return popCrew;
    }

    public void setPopCrew(double popCrew) {
        this.popCrew = popCrew;
    }

    public double getPopPremier() {
        return popPremier;
    }

    public void setPopPremier(double popPremier) {
        this.popPremier = popPremier;
    }

    public double getPopSecond() {
        return popSecond;
    }

    public void setPopSecond(double popSecond) {
        this.popSecond = popSecond;
    }

    public double getPopTroisieme() {
        return popTroisieme;
    }

    public void setPopTroisieme(double popTroisieme) {
        this.popTroisieme = popTroisieme;
    }
    
    public double getCrewVivant() {
        return crewVivant;
    }

    public void setCrewVivant(double crewVivant) {
        this.crewVivant = crewVivant;
    }

    public double getCrewMort() {
        return crewMort;
    }

    public void setCrewMort(double crewMort) {
        this.crewMort = crewMort;
    }

    public double getPremierVivant() {
        return premierVivant;
    }

    public void setPremierVivant(double premierVivant) {
        this.premierVivant = premierVivant;
    }

    public double getPremierMort() {
        return premierMort;
    }

    public void setPremierMort(double premierMort) {
        this.premierMort = premierMort;
    }

    public double getSecondVivant() {
        return SecondVivant;
    }

    public void setSecondVivant(double SecondVivant) {
        this.SecondVivant = SecondVivant;
    }

    public double getSecondMort() {
        return SecondMort;
    }

    public void setSecondMort(double SecondMort) {
        this.SecondMort = SecondMort;
    }

    public double getTroisiemeVivant() {
        return TroisiemeVivant;
    }

    public void setTroisiemeVivant(double TroisiemeVivant) {
        this.TroisiemeVivant = TroisiemeVivant;
    }

    public double getTroisiemeMort() {
        return TroisiemeMort;
    }

    public void setTroisiemeMort(double TroisiemeMort) {
        this.TroisiemeMort = TroisiemeMort;
    }
    
    public double getNbH() {
        return nbH;
    }

    public void setNbH(int nbH) {
        this.nbH = nbH;
    }

    public double getNbF() {
        return nbF;
    }

    public void setNbF(int nbF) {
        this.nbF = nbF;
    }

    public ArrayList<Passager> getListePass() {
        return ListePass;
    }

    public void setListePass(ArrayList<Passager> ListePass) {
        this.ListePass = ListePass;
    }

    public String getPassag() {
        return Passag;
    }

    public void setPassag(String Passag) {
        this.Passag = Passag;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSexe() {
        return sexe;
    }

    public void setSexe(int sexe) {
        this.sexe = sexe;
    }

    public int getClasse() {
        return classe;
    }

    public void setClasse(int classe) {
        this.classe = classe;
    }

    public int getSurvivant() {
        return survivant;
    }

    public void setSurvivant(int survivant) {
        this.survivant = survivant;
    }

}
