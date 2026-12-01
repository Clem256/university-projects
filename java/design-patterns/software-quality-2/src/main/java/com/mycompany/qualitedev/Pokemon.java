/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.qualitedev;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Pokemon {

    private String nom;
    private String type1;
    private String type2;
    private int pv;
    private int att;
    private int def;
    private int att_spe;
    private int def_spe;
    private int speed;
    private final ArrayList<String> Forces = new ArrayList<>();
    private final ArrayList<String> Faiblesses = new ArrayList<>();
    private final ArrayList<String> Immunites = new ArrayList<>();
    private String etat = "En vie";
    /**
     * Constructeur qui définit toute les stats du pokemon
     * @param nom
     * @param type1
     * @param type2
     * @param pv
     * @param att
     * @param def
     * @param att_spe
     * @param def_spe
     * @param speed 
     */
    public Pokemon(String nom, String type1, String type2, int pv, int att, int def, int att_spe, int def_spe, int speed) {
        this.nom = nom;
        this.type1 = type1;
        this.type2 = type2;
        this.pv = pv;
        this.att = att;
        this.def = def;
        this.att_spe = att_spe;
        this.def_spe = def_spe;
        this.speed = speed;
    }
    /**
     * Liste getter/setter
     * @return 
     */
    public String getType1() {
        return type1;
    }

    public String getType2() {
        return type2;
    }

    public String getNom() {
        return nom;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public int getAtt() {
        return att;
    }

    public void setAtt(int att) {
        this.att = att;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public int getAtt_spe() {
        return att_spe;
    }

    public void setAtt_spe(int att_spe) {
        this.att_spe = att_spe;
    }

    public int getDef_spe() {
        return def_spe;
    }

    public void setDef_spe(int def_spe) {
        this.def_spe = def_spe;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void addForce(String force) {
        this.Forces.add(force);
    }

    public void addFaiblesse(String faiblesse) {
        this.Faiblesses.add(faiblesse);
    }

    public void addImmunite(String immunite) {
        this.Immunites.add(immunite);
    }
    /**
     * 
     * @param type1
     * @param type2
     * @param p
     * @return 
     */
    private boolean super_efficace(String type1, String type2, Pokemon p) {
        boolean fort = false;
        for (String t : Forces) {
            if ((p.getType1().equals(t)) || (p.getType2().equals(t))) {
                fort = true;
            }
        }
        return fort;
    }
    /**
     * Méthode qui permet de calculer si un type a est peu efficace sur un type b
     * @param type1
     * @param type2
     * @param p
     * @return 
     */
    private boolean peu_efficace(String type1, String type2, Pokemon p) {
        boolean faible = false;
        for (String t : Faiblesses) {
            if ((p.getType1().equals(t)) || (p.getType2().equals(t))) {
                faible = true;
            }
        }
        return faible;
    }
    /**
     * Méthode qui permet de calculer si un type a est immunisée sur un type b
     * @param type1
     * @param type2
     * @param p
     * @return 
     */
    public boolean est_immunise(String type1, String type2, Pokemon p) {
        boolean immu = false;
        for (String t : Immunites) {
            if ((p.getType1().equals(t)) || (p.getType2().equals(t))) {
                immu = true;
            }
        }
        return immu;
    }
    /**
     * Méthode qui permet de calculer les dégats infliger lors d'une attaque , d'un pokemon a à un pokemon b
     * @param p 
     */
    public void attaque(Pokemon p) {
        if (!p.getEtat().equals("KO")) {
            if (super_efficace(this.type1, this.type2, p)) {
                System.out.println(this.nom + " attaque " + p.nom + " !");
                p.setPv(p.getPv() - (this.att * 2));
                System.out.println("l'attaque est super efficace !");
                if (p.getEtat().equals("En vie")) {
                    System.out.println(p.getNom() + " n'a plus que " + p.getPv() + " pv !");
                } else {
                    est_mort(p);
                }

            }
            if (peu_efficace(this.type1, this.type2, p)) {
                p.setPv(p.getPv() - ((int) (this.att * 0.5)));
                System.out.println("l'attaque n'est pas très efficace...");
                System.out.println(p.getNom() + " n'a plus que " + p.getPv() + " pv !");
            } else {
                est_mort(p);
            }
            if (est_immunise(this.type1, this.type2, p)) {
                System.out.println("l'ennemi est immunisé");
            }
        } else {
            System.out.println("le pokemon adverse est déjà KO");
        }
    }
    /**
     * Méthode qui permet de savoir si un pokemon est mort
     * @param p 
     */
    private void est_mort(Pokemon p) {
        if ((p.getPv() <= 0) && (!p.getEtat().equals("KO"))) {
            p.setEtat("KO");
            System.out.println(p.getNom() + " est KO");
        }
    }
}
