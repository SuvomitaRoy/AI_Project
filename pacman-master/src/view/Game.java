package view;

import data.Map;
import logic.AI;
import logic.Ghost;
import logic.Pacman;
import javax.swing.*;
import java.util.ArrayList;

public class Game {

    private Map map;
    private Canvas canvas;
    private AI ai;

    private Pacman pacman; // Pacman object
    private Ghost[] ghosts; // all ghosts

    public Game(int level) {
        map = new Map(level);
        canvas = Canvas.getCanvas();
        ai = new AI(map);

        // Initialize Pacman object at map coordinates
        pacman = new Pacman(map.getTailleCase(), map.getPMX(), map.getPMY());

        // Initialize ghosts
        ArrayList<Integer[]> positions = map.getPGhost();
        ghosts = new Ghost[positions.size()];
        String[] colors = {"redG", "blueG", "orangeG", "pinkG"};
        for (int i = 0; i < positions.size(); i++) {
            Integer[] pos = positions.get(i);
            ghosts[i] = new Ghost(map.getTailleCase(), pos[0], pos[1], colors[i % colors.length]);
        }
    }

    public void run() {
        Timer timer = new Timer(125, e -> update());
        timer.start();
    }

    private void update() {
        // 1. Ask AI for next move
        String move = ai.findNextMove();

        // 2. Move Pacman
        pacman.move(move);

        // 3. Move ghosts
        for (Ghost g : ghosts) {
            g.move();
        }

        // 4. Draw everything
        map.draw(); // walls + pellets
        for (Ghost g : ghosts) {
            g.draw();
        }
        pacman.draw();

        // 5. Update score/lives (dummy values)
        canvas.redraw(0, 3, "0");
    }

    public static void main(String[] args) {
        Game game = new Game(1);
        game.run();
    }
}
