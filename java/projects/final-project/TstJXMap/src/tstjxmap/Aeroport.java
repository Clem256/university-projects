/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tstjxmap;

/**
 *
 * @author User
 */
public class Aeroport {
    String code;
    String nom;
    int latDeg;
    int latMin;
    int latSec;
    String latOrient;
    int lonDeg;
    int lonMin;
    int lonSec;
    String lonOrient;

    public Aeroport(String code, String nom, int latDeg, int latMin, int latSec, String latOrient, int lonDeg, int lonMin, int lonSec, String lonOrient) {
        this.code = code;
        this.nom = nom;
        this.latDeg = latDeg;
        this.latMin = latMin;
        this.latSec = latSec;
        this.latOrient = latOrient;
        this.lonDeg = lonDeg;
        this.lonMin = lonMin;
        this.lonSec = lonSec;
        this.lonOrient = lonOrient;
    }
}
