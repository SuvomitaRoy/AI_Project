package logic;

import data.Map;
import view.Gomme;
import view.Wall;

/**
 * Simple AI for Pac-Man that computes the next move on the map grid.
 * Works entirely in grid coordinates to avoid ArrayIndexOutOfBounds.
 */
public class AI {

    private Map map;
    private int rows, cols;

    public AI(Map map) {
        this.map = map;
        this.rows = map.getMap().length;
        this.cols = map.getMap()[0].length;
    }

    /**
     * Return the next move as "UP", "DOWN", "LEFT", or "RIGHT".
     * Works in grid coordinates internally.
     */
    public String findNextMove() {
        int pacX = map.getPMX(); // pixel
        int pacY = map.getPMY(); // pixel
        int tailleCase = map.getTailleCase();

        // Convert pixel coordinates to grid coordinates
        int gridX = pacX / tailleCase;
        int gridY = pacY / tailleCase;

        // Check possible moves and pick the first legal one (simple AI)
        if (canMove(gridY - 1, gridX)) return "UP";
        if (canMove(gridY + 1, gridX)) return "DOWN";
        if (canMove(gridY, gridX - 1)) return "LEFT";
        if (canMove(gridY, gridX + 1)) return "RIGHT";

        return "UP"; // fallback
    }

    /**
     * Check if Pac-Man can move to the grid cell (y, x)
     */
    private boolean canMove(int y, int x) {
        // Out-of-bounds check
        if (y < 0 || y >= rows || x < 0 || x >= cols) return false;

        Object f = map.getMap()[y][x];

        // Cannot move into a wall
        if (f instanceof Wall) return false;

        // Legal move
        return true;
    }
}
