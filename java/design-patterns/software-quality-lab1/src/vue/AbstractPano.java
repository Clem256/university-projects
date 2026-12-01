/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vue;

import javax.swing.JPanel;
import tp1qualitedev.Data;

/**
 *
 * @author User
 */
public abstract class AbstractPano extends JPanel{
    protected Data d;
    public int d1 = 500;
    public int s2 = 500;
    public AbstractPano(Data d){
        this.d = d;
    }
    
}
