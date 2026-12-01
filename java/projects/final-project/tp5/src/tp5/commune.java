/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5;

/**
 *
 * @author User
 */
public class commune {
    private int numero;
    private String Nom;
    private String code_postal;
    
    public commune(int numero,String nom,String code_postal){
        this.numero = numero;
        this.Nom = nom;
        this.code_postal = code_postal;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String Nom) {
        this.Nom = Nom;
    }

    public String getCode_postal() {
        return code_postal;
    }

    public void setCode_postal(String code_postal) {
        this.code_postal = code_postal;
    }
    public String toString(){
        String texte = " ";
        if (numero < 10){
            numero += 0;
        }
        texte = texte + "Departement : " + this.numero + "  " + "nom : " + this.Nom + "    " + "code postal : " + this.code_postal;
        return texte;
    }
}
