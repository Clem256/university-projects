/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp1qualitedev;

/**
 *
 * @author User
 */
public class Passager {
    String Identifiant  ;
    int age , survivants , classe , sexe;
    public Passager(String Identifiant , int classe , int age , int sexe , int survivants) {
        this.Identifiant = Identifiant;
        this.classe = classe;
        this.age = age;
        this.sexe = sexe;
        this.survivants = survivants;
    }

    public String getIdentifiant() {
        return Identifiant;
    }

    public void setIdentifiant(String Identifiant) {
        this.Identifiant = Identifiant;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSurvivants() {
        return survivants;
    }

    public void setSurvivants(int survivants) {
        this.survivants = survivants;
    }

    public int getClasse() {
        return classe;
    }

    public void setClasse(int classe) {
        this.classe = classe;
    }

    public int getSexe() {
        return sexe;
    }

    public void setSexe(int sexe) {
        this.sexe = sexe;
    }


    
}
