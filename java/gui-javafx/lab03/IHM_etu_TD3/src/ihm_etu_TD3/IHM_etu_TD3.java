/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ihm_etu_TD3;

import packModele.Grille;
import packVue.MaFenetre;


public class IHM_etu_TD3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        MaFenetre fen=new MaFenetre(new Grille(2));
        fen.setVisible(true);
        
    }
    
}
