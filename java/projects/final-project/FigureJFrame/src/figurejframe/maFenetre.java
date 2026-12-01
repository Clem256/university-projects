/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figurejframe;

import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author User
 */
public class maFenetre extends JFrame{
    
    JButton bouton;
    JComponent composant;
    init();

  public void init(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel pano = new JPanel();
        pano.setLayout(new GridBagLayout());
        JButton button = new JButton("Clear");
        composant = new MonComposant();
        
        
    }
  
}
