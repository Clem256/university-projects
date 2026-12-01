/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.*;

import java.awt.Color;
import java.awt.Point;
import java.util.Objects;
import java.util.Random;

/**
 *
 * @author adrien.peytavie
 */
public class Controller_Add {
    private final ShapeManager data;
    
    public Controller_Add(ShapeManager d)
    {
        data = d;
    }
    
    public void control(String name, Color color)
    {
        Random rand= new Random(System.currentTimeMillis());
        switch (name) {
            case "Circle":
                data.add(Factory.createCircle(color));
                break;
            case "Rectangle":
                data.add(Factory.createRectangle(color));
                break;
            case "Square":
                data.add(Factory.createSquare(color));
                break;
            default:
                throw new IllegalArgumentException("erreur, inconnu");
        }


    }
}
