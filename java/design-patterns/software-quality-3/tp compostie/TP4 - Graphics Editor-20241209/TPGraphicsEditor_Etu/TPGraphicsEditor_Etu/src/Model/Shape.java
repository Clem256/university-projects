package Model;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
import java.awt.Rectangle;

public abstract class Shape {
    public abstract String toString(int padding);
    public abstract String getType();
    public abstract Rectangle getBox();
    public abstract void draw(Graphics g);
    public abstract DefaultMutableTreeNode getJTreeNodes();
}
