/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.qualitedev;

import com.mycompany.qualitedev.type.TypeAffiniter;

/**
 *
 * @author User
 */
public class Qualitedev {

    public static void main(String[] args) {

        FenetreEntree mf = new FenetreEntree();
        mf.setVisible(true);

            TypeAffiniter ta = new TypeAffiniter(TypeAffiniter.PokemonType.NORMAL, TypeAffiniter.PokemonType.EAU, TypeAffiniter.PokemonType.PLANTE, TypeAffiniter.PokemonType.ELECTRIQUE);
    }
}
