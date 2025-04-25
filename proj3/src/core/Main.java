package core;
import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        displayMenu();
    }

    //helper methods - will need to one to display the menu
    //and another to then start up the game

    public static void displayMenu() {
        int canvasWidth = 80;
        int canvasHeight = 60;

        StdDraw.setCanvasSize(canvasWidth*12, canvasHeight*12);
        StdDraw.setXscale(0, canvasWidth);
        StdDraw.setYscale(0, canvasHeight);
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.enableDoubleBuffering();

        createMenuScreen();

    }
    public static void createMenuScreen() {
        StdDraw.clear(StdDraw.BLACK);
        Font title = new Font("Courier New", Font.BOLD, 50);
        Font sub = new Font("Courier New", Font.PLAIN, 28);

        StdDraw.setFont(title);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.text(40, 30, "CS61B: λambdaCraft");

        StdDraw.setFont(sub);
        StdDraw.text(40, 20, "New Game (N)");
        StdDraw.text(40, 18, "Load Game (L)");
        StdDraw.text(40, 16, "Quit (Q)");

        StdDraw.show();

        while (true) {
            if(StdDraw.hasNextKeyTyped()) {
                char input = Character.toUpperCase(StdDraw.nextKeyTyped());

                //Check for inputs
                if(input == 'Q') {

                } else if(input == '')
            }

        }
    }
}
