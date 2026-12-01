/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package neige;

/**
 *
 * @author User
 */
public abstract class Materiel {
    private String reference;
    private boolean dispo;

    public Materiel(String reference, boolean dispo) {
        this.reference = reference;
        this.dispo = dispo;
    }
    public Materiel(String reference) {
        this.reference = reference;
    }
    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public boolean isDispo() {
        return dispo;
    }

    public void setDispo(boolean dispo) {
        this.dispo = dispo;
    }
    @Override
    public String toString(){
        return "Ref :" + this.reference + "\n" + "Disponible : " + this.dispo ;
    }
    @Override
      public boolean equals(Object o) {
        if (o == null || !(o instanceof Materiel)) return false;
        Materiel materiel = (Materiel) o;
        if (this.reference.compareTo(materiel.reference)==0)
            return true;
        else return false;
    }
      public abstract double getPrixJournee();
}
