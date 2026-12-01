/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package td1213;

import java.util.ArrayList;
import java.util.List;
import jdk.dynalink.Operation;


/**
 *
 * @author User
 */
public class CompteBancaire implements Operation{
 public final String iban;
    public int solde = 0;
    public List<Operation> listeOperations;

    public CompteBancaire(String iban, int solde) {
        this.iban = iban;
        this.solde = solde;
        this.listeOperations = new ArrayList<Operation>();
    }
        public int getSolde() {
        return solde;
    }

    public void setSolde(int solde) {
        this.solde = solde;
    }

    public List<Operation> getListeOperations() {
        return listeOperations;
    }

    public void setListeOperations(List<Operation> listeOperations) {
        this.listeOperations = listeOperations;
    }
    public void ajouterOperation(int montant, int j, int m, int a) throws MontantException, DateException {
    
        if (m < 1 || m > 12) {
            throw new DateException("Numéro de mois incorrect");
        }
        if (j < 1 || j > 31) {
            throw new DateException("Numéro de jour incorrect");
        }

       
        int nouveauSolde = solde + montant;
        if (nouveauSolde < 0) {
            throw new MontantException("Solde négatif");
        }
        if (montant < 0 && montant < -10000) {
            throw new MontantException("Plafond dépassé");
        }

       // listeOperations.add(new Operation(montant, j, m, a));
        solde = nouveauSolde;
        

    }
}
