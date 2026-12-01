import javax.swing.*;
import java.awt.*;

public class CustomPanel extends JPanel {

    private int rows;
    private int cols;

    public CustomPanel(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Call the superclass's method

        // Get the width and height of the panel
        int width = getWidth();
        int height = getHeight();

        // Calculate the width and height of each cell
        int cellWidth = width / cols;
        int cellHeight = height / rows;

        // Draw the vertical lines
        for (int i = 0; i <= cols; i++) {
            int x = i * cellWidth;
            g.drawLine(x, 0, x, height);
        }

        // Draw the horizontal lines
        for (int i = 0; i <= rows; i++) {
            int y = i * cellHeight;
            g.drawLine(0, y, width, y);
        }
    }
}