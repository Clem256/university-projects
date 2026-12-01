//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Skis s=new Skis(180,"S034","Rossignol");
        Chaussures c=new Chaussures(42,"C45");
        Luge l=new Luge(1,"L233");

        //A decommenter pour la question 6
        System.out.println(s);
        System.out.println(c);
        System.out.println(l);

        AgenceLocation agence=new AgenceLocation();
        agence.ajouterMateriel(new Skis(170,"Rossignol","S124"));
        agence.ajouterMateriel(new Skis(170,"Atomic","S132"));
        agence.ajouterMateriel(new Skis(180,"Decathlon","S245"));
        agence.ajouterMateriel(new Chaussures(43,"C3456"));
        agence.ajouterMateriel(new Chaussures(44,"C124"));
        agence.ajouterMateriel(new Luge(2,"L123"));
        agence.ajouterMateriel(new Luge(1,"L234"));
        agence.ajouterMateriel(new Luge(1,"L777"));
        agence.ajouterMateriel(new Luge(2,"L777")); //doit être ignorée

        agence.consulterFiche("L123");
        agence.consulterFiche("S132");
        agence.consulterFiche("S321"); // ne fait rie
//
//        agence.LouerLuge(2);
//        agence.LouerLuge(2);//pas possible normalement car plus de luges dispo

    }
}