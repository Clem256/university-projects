/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sortieminibus.metier;

/**
 *
 * @author User
 */

public class MiniBus {
    private String nomMinibus;
    private int capacite;


    public String getNomMinibus() {
        return nomMinibus;
    }

    public void setNomMinibus(String nomMinibus) {
        this.nomMinibus = nomMinibus;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    @Override
    public String toString() {
        return "NomMinibus: " + nomMinibus + ", Capacite: " + capacite;
    }
}