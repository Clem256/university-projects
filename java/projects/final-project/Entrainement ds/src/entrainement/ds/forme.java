/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entrainement.ds;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class forme extends objet {
    private couleur col;
    private String f;
    private String fo;
    private List<String> a = new ArrayList<>();

    public forme(String forme, couleur couleur) {
        this.col = couleur;
        this.f = forme;
        System.out.println(this.col);
        System.out.println(this.f);
        this.a.add(this.f);
        this.fo = this.a.get(0);
        System.out.println(this.fo);
    }

    @Override
    public void t() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
