/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ihm.td11;

import java.sql.*;

/**
 *
 * @author User
 */
public class IHMTd11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, SQLException {

        Class.forName("org.sqlite.JDBC").newInstance();
        Connection cnx = (Connection) DriverManager.getConnection("jdbc:sqlite:musique.sqlite"); //connection bd
        Statement lien = cnx.createStatement(); //établit lien de connection

//      ResultSet rs = lien.executeQuery("SELECT nom FROM Artistes"); //q1
//      ResultSet rs = lien.executeQuery("SELECT titre FROM Titres where idArtiste = 1"); //q2 , faire une jointure avec le titre
        ResultSet rs = lien.executeQuery("SELECT Albums.nom , Titres.titre FROM Albums join AlbumsTitres on AlbumsTitres.idAlbum = Albums.id join Titres on Titres.id = AlbumsTitres.idTitre"); //q1

        while (rs.next()) {

            String nom = rs.getString(1); //
            String nom2 = rs.getString(2);

            System.out.println("id:" + nom);
            System.out.println("titre :" + nom2);

        }
        System.out.println("_______________________________");
        int valeur = lien.executeUpdate("DELETE FROM Albums WHERE nom = 'Petite amie'");
        ResultSet r2 = lien.executeQuery("SELECT Albums.nom , Titres.titre FROM Albums join AlbumsTitres on AlbumsTitres.idAlbum = Albums.id join Titres on Titres.id = AlbumsTitres.idTitre"); //q1

        while (r2.next()) {

            String nom = r2.getString(1);
            String nom2 = r2.getString(2);

            System.out.println("id:" + nom);
            System.out.println("titre :" + nom2);

        }
        // close tout pour éviter les problèmes
//        if (rs != null) {
//            rs.close();
//        }
//        if (r2 != null) {
//            r2.close();
//        }
//        if (lien != null) {
//            lien.close();
//        }
//        if (cnx != null) {
//            cnx.close();
//        }
    }

}
