/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figurejframe;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.util.ArrayList;
import javax.swing.JComponent;
import java.awt.*; 
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*; 
import java.awt.geom.Line2D;
/**
 *
 * @author User
 */
public class MonComposant extends JComponent implements MouseListener{
    ArrayList<Point> liste = new ArrayList<>(); 
    @Override
    public Dimension getPreferredSize(){
        Dimension res = this.size();
        return res;
    }
    @Override
    public void paintComponent(Graphics g){
        g.setColor(Color.blue);
       
        for (int i = 0 ; i < liste.size() ; i ++){
            g.drawLine(liste.get(i).x , liste.get(i).y , liste.get(i+1).x , liste.get(i+1).y);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mousePressed(MouseEvent e) {
        liste.add(new Point(e.getX(), e.getY()));
    }


    @Override
    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mouseExited(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
