package com.devops;
public class Commande {
    private int numeroCommande;
    private int numeroClient;
    private Article article;
    public Commande() {

    }
    public Commande(int numeroCommande, int numeroClient, Article article){
        this.numeroCommande = numeroCommande;
        this.numeroClient = numeroClient;
        this.article = article;
    }

    public int getNumeroCommande() {
        return numeroCommande;
    }

    public void setNumeroCommande(int numeroCommande) {
        this.numeroCommande = numeroCommande;
    }

    public int getNumeroClient() {
        return numeroClient;
    }

    public void setNumeroClient(int numeroClient) {
        this.numeroClient = numeroClient;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }
}