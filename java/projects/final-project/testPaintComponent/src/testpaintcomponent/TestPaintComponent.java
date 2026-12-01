/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testpaintcomponent;

import javax.swing.JFrame;

/**
 *
 * @author User
 */
public class TestPaintComponent {

    /**
     * @param args the command line arguments
     */
 public static void main(String[] args) {
        // Create a JFrame to hold the panel
        JFrame frame = new JFrame("Grid Painting Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create an instance of the grid panel with specified rows and columns
        GridPanel gridPanel = new GridPanel(5, 5);

        // Add the panel to the frame
        frame.add(gridPanel);

        // Set the size of the frame
        frame.setSize(400, 400);

        // Center the frame on the screen
        frame.setLocationRelativeTo(null);

        // Make the frame visible
        frame.setVisible(true);
    }
    
}
