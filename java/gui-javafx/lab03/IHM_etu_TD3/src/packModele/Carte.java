/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package packModele;


public class Carte implements Comparable{
    private int valeur;
    private Couleur couleur;

    public Carte(int valeur, Couleur couleur) {
        this.valeur = valeur;
        this.couleur = couleur;
    }

    
    
    /**
     * Redéfinition de equals
     * @param obj l'objet à comparer
     * @return true si même valeur et même couleur, false sinon
     */
    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Carte){
            Carte c=(Carte)obj;
            return this.valeur==c.valeur && this.couleur==c.couleur;
        }
        return false;
    }

    /**
     * Redéfinition de compareTo (ne prend en compte que les valeurs, ne tient pas compte de la couleur)
     * @param o l'objet  comparer
     * @return -1 si this.valeur avant o.valeur (ou o n'est pas une carte), 0 si this.valeur=o.valeur, +1 sinon
     */
    @Override
    public int compareTo(Object o) {
        if(o instanceof Carte){
            Carte c=(Carte)o;
            if(this.valeur<c.valeur)
                return -1;
            if(this.valeur>c.valeur)
                return 1;
            return 0;
        }
        return -1;
    }
    
    /**
     * Redéfinition toString
     * @return 
     */
    @Override
    public String toString() {
        String s="";
        switch(this.valeur){
            case 14:
                s+="A";break;
            case 13:
                s+="R";break;
            case 12:
                s+="D";break;
            case 11:
                s+="V";break;
            case 10:
                s+="X";break;
            default:
                s+=this.valeur;
        }
        switch(this.couleur){
            case Pique:
                s+="P";break;
            case Coeur:
                s+="C";break;
            case Carreau:
                s+="K";break;
            case Trefle:
                s+="T";break;
        }
        return s;
    }
    
    
}
