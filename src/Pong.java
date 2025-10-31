package src;

import java.awt.Dimension;
import src.JGame.Game;

public class Pong {

    public static void main(String[] args) {

        // System.setProperty("sun.java2d.d3d", "false");
        // System.setProperty("sun.java2d.opengl", "false");
        // System.setProperty("sun.java2d.ddscale", "false");

        GameScreen screen = new GameScreen();
        Game game = new Game("Pong", 100, new Dimension(100, 100), true, screen);

    }

}