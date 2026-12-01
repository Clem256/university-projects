
public class Main {

    public static void main(String[] args) {
        Dossier root = new Dossier("root");
        Dossier doss1 = new Dossier("Doss1");
        Dossier doss2 = new Dossier("Doss2");
        Dossier doss11 = new Dossier("Doss11");
        Fichier fich1 = new Fichier("fichier1" , ".txt");
        Fichier fich12 = new Fichier("fichier12" , ".txt");
        Fichier fich112 = new Fichier("fichier112" , ".txt");
        root.ajouter(fich1);
        root.ajouter(fich12);
        root.ajouter(fich112);
        doss1.ajouter(fich1);
        doss2.ajouter(fich12);
        doss11.ajouter(fich112);
        System.out.println("Nb dossier : " + root.compte());
    }

}
