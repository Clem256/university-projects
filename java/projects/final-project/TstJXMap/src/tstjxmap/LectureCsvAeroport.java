/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tstjxmap;

/**
 *
 * @author User
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectureCsvAeroport {
    public static List<Aeroport> lireTXT(String cheminFichier) {
        List<Aeroport> aeroports = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("aeroports.txt"))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] valeurs = ligne.split("\\s+"); // Utiliser "\\s+" pour séparer par espaces ou tabulations
                String code = valeurs[0];
                String nom = valeurs[1];
                int latDeg = Integer.parseInt(valeurs[2]);
                int latMin = Integer.parseInt(valeurs[3]);
                int latSec = Integer.parseInt(valeurs[4]);
                String latOrient = valeurs[5];
                int lonDeg = Integer.parseInt(valeurs[6]);
                int lonMin = Integer.parseInt(valeurs[7]);
                int lonSec = Integer.parseInt(valeurs[8]);
                String lonOrient = valeurs[9];
                aeroports.add(new Aeroport(code, nom, latDeg, latMin, latSec, latOrient, lonDeg, lonMin, lonSec, lonOrient));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return aeroports;
    }
}
