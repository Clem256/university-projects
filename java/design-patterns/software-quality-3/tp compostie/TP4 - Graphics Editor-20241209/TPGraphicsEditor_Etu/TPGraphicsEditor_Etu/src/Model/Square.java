package Model;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
//group = shape
public class Square extends Shape{
    private final Point center;
    private final double val;
    Color color;

    public Square(Point point ,Color c ,  double val) {
        this.val = val;
        this.center = point;
        this.color = c;
    }
    public java.awt.Rectangle getBox(){
        return new java.awt.Rectangle(center.x, center.y, (int) val , (int) val);
    }
    public String getType(){
        return "Square" + "(" + val + ")";
    }

    public String toString(int padding){
        String str = "";
        str += ", " + getType() + "(" + center + ")" ;
        return str;
    }
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(center.x , center.y , (int)val , (int)val);
        g.setColor(Color.black);
        g.drawRect(center.x , center.y , (int)val , (int)val);
        g.setColor(new Color(0, 0, 0, 0));
        g.fillRect(center.x, center.y, (int)val, (int)val);
        g.setColor(Color.black);
        g.drawRect(center.x, center.y, (int)val, (int)val);
    }
    public DefaultMutableTreeNode getJTreeNodes() {

        return new DefaultMutableTreeNode(getType()+ "(Center["+center.x+", "+center.y +"], Valeur["+val+"]");
    }
}
