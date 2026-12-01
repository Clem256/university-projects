/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Observable;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

/**
 *
 * @author adrien.peytavie
 */
public class ShapeManager extends Observable {

    ArrayList<Circle> shapes;
    ArrayList<Rectangle> RectangleArrayList;
    ArrayList<Square> squareArrayList;
    ArrayList<Objects> root;
    public ShapeManager()
    {
        shapes = new ArrayList<>();
        root = new ArrayList<>();
        RectangleArrayList = new ArrayList<>();
        squareArrayList = new ArrayList<>();
    }

    public void init()
    {
    }

    public void add(Shape shape) {
        if (shape instanceof Circle) {
            shapes.add((Circle) shape);
            System.out.println("Ajout cercle shape");
        }  if (shape instanceof Rectangle) {
            RectangleArrayList.add((Rectangle) shape);
            System.out.println("Ajout shape rectangle");
        }  if (shape instanceof Square) {
            squareArrayList.add((Square) shape);
            System.out.println("Ajout shape square");
        }
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Data{\n" + "  shape{\n" + shapes.toString() + "  }\n}";
    }
    public void reset(){
        shapes.clear();
        setChanged();
        notifyObservers();
    }
    public void drawCircle(Graphics graphics) {
        for (Circle circle : shapes)
            circle.draw(graphics);

    }
    public void drawRectangle(Graphics graphics){
        for (Rectangle rectangle : RectangleArrayList)
            rectangle.draw(graphics);
    }
    public void drawSquare(Graphics graphics){
        for (Square square : squareArrayList)
            square.draw(graphics);
    }
    public DefaultTreeModel getTreeModel() {

        DefaultMutableTreeNode treeNode = new DefaultMutableTreeNode("root");

        for (Circle circle : shapes)
            treeNode.add(circle.getJTreeNodes());
        for (Rectangle rectangle : RectangleArrayList){
            treeNode.add(rectangle.getJTreeNodes());
        }
        for (Square square : squareArrayList){
            treeNode.add(square.getJTreeNodes());

        }
        return new DefaultTreeModel(treeNode);
    }

}
