package Model;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;


public class Rectangle extends Shape{
    private final Point center;
    private final double longeur;
    private final double largeur;
    Color color;

    public Rectangle(Point point ,Color c ,  double longeur, double largeur) {
        this.longeur = longeur;
        this.largeur = largeur;
        this.center = point;
        this.color = c;
    }
    public java.awt.Rectangle getBox(){
        return new java.awt.Rectangle(center.x, center.y, (int) longeur , (int) largeur);
    }
    public String getType(){
        return "Rectangle" + "(" + longeur + ")" + "(" + largeur + ")";
    }

    public String toString(int padding){
        String str = "";
        str += ", " + getType() + "(" + center + ")" ;
        return str;
    }
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(center.x , center.y , (int)largeur , (int)longeur);
        g.setColor(Color.black);
        g.drawRect(center.x , center.y , (int)largeur , (int)longeur);
        g.setColor(new Color(0, 0, 0, 0));
        g.fillRect(center.x, center.y, (int)largeur, (int)longeur);
        g.setColor(Color.black);
        g.drawRect(center.x, center.y, (int)largeur, (int)longeur);
    }
    public DefaultMutableTreeNode getJTreeNodes() {
        return new DefaultMutableTreeNode(getType()+ "(Center["+center.x+", "+center.y +"], Long["+longeur+"] , Larg["+largeur+"]");
    }
}
