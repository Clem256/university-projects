/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
/**
 *
 * @author adrien.peytavie
 */
public class Circle extends Shape{
    private final Point center;
    private final double radius;
    Color color;

    
    public Circle(Point p, Color c){
       center = p;
       radius = 100;
       color = c;
    }
    
    public Rectangle getBox()
    {
        return new Rectangle(center.x, center.y, (int)(radius), (int)( radius));
    }
   
    public String getType()
    {
        return "Circle"; 
    }
    @Override
    public String toString(int padding) {
        String str = "";
        
        str += getType() + "(" + center +")";
        
        return str;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(center.x, center.y, (int)getRadius(), (int)getRadius());
        g.setColor(Color.black);
        g.drawOval(center.x, center.y, (int)getRadius(), (int)getRadius());
        g.setColor(new Color(0, 0, 0, 0));
        g.fillRect(center.x, center.y, (int)getRadius(), (int)getRadius());
        g.setColor(Color.black);
        g.drawRect(center.x, center.y, (int)getRadius(), (int)getRadius());
    }

    public DefaultMutableTreeNode getJTreeNodes() {
 
        return new DefaultMutableTreeNode(getType()+ "(Center["+center.x+", "+center.y +"], R["+radius+"]");
    }

    public Point getCenter() {
        return center;
    }

    public double getRadius() {
        return radius;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
