/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recettescocktails;

/**
 *
 * @author User
 */
public class Recettescocktails {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                System.out.println("--------Recettes de cocktails--------");
                Ingredient jusOrange = new Jus("jus d'orange", Couleur.ambre);
                Ingredient jusCitron= new Jus("jus de citron", Couleur.jaune);
                Ingredient jusCitronVert = new Jus("jus de citron vert", Couleur.vert);
                Ingredient jusAnanas = new Jus("jus d'ananas", Couleur.jaune);
                Ingredient jusFruitPassion = new Jus("jus de fruit passion", Couleur.jaune);
                Ingredient siropGrenadine = new Sirop("sirop de grenadine", Couleur.rouge);
                Ingredient schweppes = new Soda("Schweppes", Couleur.transparent);
                Ingredient badoit = new eau("Badoit",Couleur.transparent , "gazeuse");
                Ingredient mentheFeuille = new IngrediantSolide("menthe", Couleur.vert, Unite.feuille);
                Ingredient rhumBlanc = new Alcool("Rhum blanc", Couleur.transparent, 40);
                Ingredient rhumVieux = new Alcool("Rhum vieux", Couleur.ambre, 40);
                Ingredient curacao = new Alcool("Curaçao", Couleur.bleu, 30);
                Ingredient vodka = new Alcool("Vodka", Couleur.transparent ,40);
                Ingredient tequila = new Alcool("Tequila", Couleur.ambre, 35);
                Ingredient tripleSec = new Alcool("Triple Sec", Couleur.transparent, 40);
                Ingredient gin = new Alcool("Gin", Couleur.transparent, 40);
                Ingredient sucre = new IngrediantSolide("sucre", Couleur.transparent, Unite.g);
                Ingredient citronTranche = new IngrediantSolide("tranche de citron", Couleur.jaune, Unite.tranche);
                Ingredient citronVertTranche = new IngrediantSolide("tranche de citron vert", Couleur.vert, Unite.tranche);

    }
    
}
