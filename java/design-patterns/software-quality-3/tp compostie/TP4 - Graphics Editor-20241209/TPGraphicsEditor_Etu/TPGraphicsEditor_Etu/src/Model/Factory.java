// File: TPGraphicsEditor_Etu/src/Factory/ShapeFactory.java
package Model;

import Model.Circle;
import Model.Rectangle;
import Model.Square;

import java.awt.Color;
import java.awt.Point;
import java.util.Random;

public class Factory {
    private static final Random rand = new Random(System.currentTimeMillis());
    public static Circle createCircle(Color color) {
        return new Circle(new Point(rand.nextInt(200), rand.nextInt(200)), color);
    }

    public static Rectangle createRectangle(Color color) {
        return new Rectangle(new Point(rand.nextInt(200), rand.nextInt(200)), color, 200.0, 100.0);
    }

    public static Square createSquare(Color color) {
        return new Square(new Point(rand.nextInt(200), rand.nextInt(200)), color, 100);
    }
}