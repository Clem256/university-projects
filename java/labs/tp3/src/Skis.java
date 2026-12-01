public class Skis extends Materiel{
    private int longeur;
    private String marque;
    public Skis(int longeur,String marque,String reference){
        super(reference);
        this.longeur = longeur;
        this.marque = marque;
    }

    public int getLongeur() {
        return longeur;
    }

    public void setLongeur(int longeur) {
        this.longeur = longeur;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }
    @Override
    public String toString() {
        String texte = "";
        texte = texte + "Skis" + "\n" + "Marque :" + marque + "\n" + "Longeur : " + longeur + "\n" + super.toString();
        return texte;
    }

    @Override
    public double getPrixJournee() {
        int prix;
        if ("Roussignol".equals(marque)) {
            prix = 20;
            return prix;
        }
        else if ("Atomic".equals(marque)){
            prix = 14;
            return prix;
        }
        else {
            prix = 12;
            return prix;
        }
    }


}
