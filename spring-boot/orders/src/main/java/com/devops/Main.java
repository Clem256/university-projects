package com.devops;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Article a = new Article(1, "Article de ouf");
        a.setDescription("bonjour a tous");
        Commande c = new Commande();
        c.setArticle(a);
        c.setNumeroCommande(1234);
        System.out.println(c.getNumeroCommande() + c.getNumeroClient());
        System.out.println(c.getArticle().getDescription() + c.getArticle().getName() + c.getArticle().getId());
    }
}