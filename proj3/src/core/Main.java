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
                if (input == 'Q') {
                    System.exit(0);
                } else if(input == 'N') {
                    getInputSeed();
                    return;
                } else {
                    LambdaCraft loadedGame = new LambdaCraft();
                    return;
                }
            }
        }
    }

    private static void getInputSeed() {
        String seed = "";
        displaySeedMenu(seed);
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char input = StdDraw.nextKeyTyped();
                if (Character.isDigit(input)) {
                    seed += input;
                } else if (input == 's' || input == 'S') {
                    LambdaCraft newGame = new LambdaCraft();
                    TERenderer rend = new TERenderer();
                    rend.initialize(80, 60); //actually rendering game
                    TETile[][] renderedWorld = newGame.playWithInputSeed("N" + seed + "S");
                    rend.renderFrame(renderedWorld);
                    startRealTimeGame(newGame, rend);
                }

                displaySeedMenu(seed);
            }
        }
    }

    private static void displaySeedMenu(String seed) {
        StdDraw.clear(StdDraw.BLACK);
        Font title = new Font("Courier New", Font.BOLD, 50);
        Font sub = new Font("Courier New", Font.PLAIN, 28);

        StdDraw.setFont(title);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.text(40, 30, "NEW WORLD");

        StdDraw.setFont(sub);
        StdDraw.text(40, 20, "ENTER SEED: " + seed + "_");
        StdDraw.show();
    }

    public static void startRealTimeGame(LambdaCraft game, TERenderer rend) {
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char input = Character.toUpperCase(StdDraw.nextKeyTyped());
                if ("WASD".indexOf(input) >= 0) {
                    game.steve.moveAvatar(input);
                    rend.renderFrame(game.getWorld());
                    startHUD(game);

                } else if (input == ':') {
                    while (!StdDraw.hasNextKeyTyped()) {
                    }
                    char next = Character.toUpperCase(StdDraw.nextKeyTyped());
                    if (next == 'Q') {
                        System.exit(0);
                    }
                }
            }
        }
    }
        public static void startHUD(LambdaCraft game) {

            TETile currTile = game.steve.getPrevTile();

            Font sub = new Font("Pixelify Sans", Font.PLAIN, 18);
            StdDraw.setFont(sub);
            StdDraw.setPenColor(StdDraw.WHITE);
            StdDraw.textLeft(1, 58, "Current Tile: " + currTile.description());
            StdDraw.show();
        }




}

