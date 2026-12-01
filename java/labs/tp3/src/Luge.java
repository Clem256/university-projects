public class Luge extends Materiel{
    private int nbPlace;
    public Luge(int nbPlace,String reference){
        super(reference);
        this.nbPlace = nbPlace;
    }

    public int getNbPlace() {
        return nbPlace;
    }

    public void setNbPlace(int nbPlace) {
        this.nbPlace = nbPlace;
    }
    public String toString() {
        String texte = "";
        texte = texte + "Luge" + "\n" + "Nombre place :" + nbPlace + "\n" + super.toString();
        return texte;
    }

    @Override
    public double getPrixJournee() {
        int prix;
        if (nbPlace == 2){
            prix = 12;
        }
        else {
            prix = 8;
        }
        return prix;
    }
}