
public class Chaussures extends Materiel{
    private int pointure;
    public Chaussures(int pointure,String reference){
        super(reference);
        this.pointure = pointure;
    }

    public int getPointure() {
        return pointure;
    }

    public void setPointure(int pointure) {
        this.pointure = pointure;
    }
    public String toString() {
        String texte = "";
        texte = texte + "Chaussure" + "\n" + "Pointure :" + pointure + "\n" + super.toString();
        return texte;
    }

    @Override
    public double getPrixJournee() {
        int prix;
        prix = 12;
        return prix;
    }
}
