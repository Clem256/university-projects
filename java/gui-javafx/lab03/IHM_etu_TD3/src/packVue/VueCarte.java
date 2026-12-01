/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package packVue;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import packModele.Carte;

public class VueCarte extends JLabel{
    private Carte carte;

    public VueCarte(Carte carte) {
        this.carte=carte;
        ImageIcon icone;
        if(carte!=null){
            icone=new ImageIcon(getClass().getResource("../images/"+carte.toString()+".png"));
        }else{
            icone=new ImageIcon(getClass().getResource("../images/dos.png"));
        }
        this.setIcon(icone);
    }

    /**
     * Récupère la carte correspondante à la vue
     * @return 
     */
    public Carte getCarte() {
        return carte;
    }

    /**
     * Change la carte
     * @param carte la nouvelle carte, si null affiche le dos d'une carte
     */
    public void setCarte(Carte carte) {
        this.carte = carte;
        if(carte!=null){
            this.setIcon(new ImageIcon(getClass().getResource("../images/"+carte.toString()+".png")));
        }else{
            this.setIcon(new ImageIcon(getClass().getResource("../images/dos.png")));
        }
    }
    
    
}
