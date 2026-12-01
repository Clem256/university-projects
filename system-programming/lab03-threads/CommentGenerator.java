/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package agregateurcommentaires;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author remi
 */
public class CommentGenerator {
    
    protected static List<String> listComments;

    public CommentGenerator() {
        String random_comment = getRandomComment();
        System.out.println(random_comment);
    }

    static {
        listComments = new ArrayList<String>();
        listComments.add("But des locaux !!!");
        listComments.add("But des visiteurs !!!");
        listComments.add("Touche en faveur des locaux");
        listComments.add("Touche en faveur des visiteurs");
        listComments.add("Hors-jeu des locaux");
        listComments.add("Hors-jeu des visiteurs");
        listComments.add("Coup-franc des locaux");
        listComments.add("Coup-franc des visiteurs");
        listComments.add("Pénalty pour les locaux");
        listComments.add("Pénalty pour les visiteurs");
        listComments.add("Remplacement d'un joueur local");
        listComments.add("Remplacement d'un joueur visiteur");
        listComments.add("6 mètres pour les locaux");
        listComments.add("6 mètres pour les visiteurs");
        listComments.add("Belle occasion pour les locaux !");
        listComments.add("Belle occasion pour les visiteurs !");
        listComments.add("Faute des locaux");
        listComments.add("Faute des visiteurs");
        listComments.add("Envahissement du terrain par des supporters !");
    }
    
    public static String getRandomComment() {
        int random_index = Math.random();
    }
    
}
