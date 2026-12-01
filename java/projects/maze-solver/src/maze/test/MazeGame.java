package maze.test; 


import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;

class Cell {
    boolean topWall = true, bottomWall = true, leftWall = true, rightWall = true;
    boolean visited = false;
    int row, col;

    Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Maze extends JPanel {
    private final int rows;
    private final int cols;
    final Cell[][] grid;
    private final Stack<Cell> stack = new Stack<>();
    private final Random rand = new Random();
    private Cell current;
    private final List<Cell> path = new ArrayList<>();
    private final int cellSize = 10;

    Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new Cell[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = new Cell(row, col);
            }
        }
        current = grid[0][0];
        current.visited = true;
        setPreferredSize(new Dimension(cols * cellSize, rows * cellSize));
        setFocusable(true);
        generateMaze();
        findPath(0, 0, rows - 1, cols - 1);
    }

    private void generateMaze() {
        stack.push(current);
        while (!stack.isEmpty()) {
            Cell next = getNextNeighbor(current);
            if (next != null) {
                removeWalls(current, next);
                stack.push(next);
                current = next;
                current.visited = true;
            } else {
                current = stack.pop();
            }
        }
    }

    private Cell getNextNeighbor(Cell cell) {
        List<Cell> neighbors = new ArrayList<>();
        int row = cell.row, col = cell.col;

        if (row > 0 && !grid[row - 1][col].visited) neighbors.add(grid[row - 1][col]);
        if (row < rows - 1 && !grid[row + 1][col].visited) neighbors.add(grid[row + 1][col]);
        if (col > 0 && !grid[row][col - 1].visited) neighbors.add(grid[row][col - 1]);
        if (col < cols - 1 && !grid[row][col + 1].visited) neighbors.add(grid[row][col + 1]);

        if (!neighbors.isEmpty()) {
            return neighbors.get(rand.nextInt(neighbors.size()));
        }
        return null;
    }

    private void removeWalls(Cell current, Cell next) {
        int x = current.col - next.col;
        if (x == 1) {
            current.leftWall = false;
            next.rightWall = false;
        } else if (x == -1) {
            current.rightWall = false;
            next.leftWall = false;
        }

        int y = current.row - next.row;
        if (y == 1) {
            current.topWall = false;
            next.bottomWall = false;
        } else if (y == -1) {
            current.bottomWall = false;
            next.topWall = false;
        }
    }

    private void findPath(int startRow, int startCol, int endRow, int endCol) {
        Queue<Cell> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];
        Map<Cell, Cell> cameFrom = new HashMap<>();

        Cell start = grid[startRow][startCol];
        Cell end = grid[endRow][endCol];
        queue.add(start);
        visited[startRow][startCol] = true;

        while (!queue.isEmpty()) {
            Cell current = queue.poll();
            if (current == end) break;

            for (Cell neighbor : getNeighbors(current)) {
                if (!visited[neighbor.row][neighbor.col]) {
                    queue.add(neighbor);
                    visited[neighbor.row][neighbor.col] = true;
                    cameFrom.put(neighbor, current);
                }
            }
        }

        path.clear();
        for (Cell at = end; at != null; at = cameFrom.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
    }

    private List<Cell> getNeighbors(Cell cell) {
        List<Cell> neighbors = new ArrayList<>();
        int row = cell.row, col = cell.col;

        if (row > 0 && !grid[row - 1][col].bottomWall && !grid[row][col].topWall) neighbors.add(grid[row - 1][col]);
        if (row < rows - 1 && !grid[row + 1][col].topWall && !grid[row][col].bottomWall) neighbors.add(grid[row + 1][col]);
        if (col > 0 && !grid[row][col - 1].rightWall && !grid[row][col].leftWall) neighbors.add(grid[row][col - 1]);
        if (col < cols - 1 && !grid[row][col + 1].leftWall && !grid[row][col].rightWall) neighbors.add(grid[row][col + 1]);

        return neighbors;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Cell cell = grid[row][col];
                int x = col * cellSize;
                int y = row * cellSize;

                g.setColor(Color.BLACK);
                if (cell.topWall) g.drawLine(x, y, x + cellSize, y);
                if (cell.bottomWall) g.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
                if (cell.leftWall) g.drawLine(x, y, x, y + cellSize);
                if (cell.rightWall) g.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
            }
        }

        g.setColor(Color.RED);
        for (Cell cell : path) {
            int x = cell.col * cellSize + cellSize / 4;
            int y = cell.row * cellSize + cellSize / 4;
            g.fillOval(x, y, cellSize / 2, cellSize / 2);
        }
    }
}


public class MazeGame extends JFrame {
    public MazeGame() {
        Maze maze = new Maze(50, 50);
        add(maze);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        MazeGame mg = new MazeGame();
    }
}
