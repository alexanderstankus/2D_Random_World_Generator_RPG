package core;
import edu.princeton.cs.algs4.StdDraw;
import net.sf.saxon.expr.ItemFilter;
import tileengine.TERenderer;
import tileengine.TETile;

import java.awt.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        displayMenu();
    }

    //helper methods - will need to one to display the menu
    //and another to then start up the game

    public static void displayMenu() {
        int canvasWidth = 80;
        int canvasHeight = 60;

        StdDraw.setCanvasSize(canvasWidth * 12, canvasHeight * 12);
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
            if (StdDraw.hasNextKeyTyped()) {
                char input = Character.toUpperCase(StdDraw.nextKeyTyped());
                //Check for inputs
                if (input == 'N') {
                    getInputSeed();
                    return;
                } else if (input == 'L') {
                    String inputForLoadedGame = loadGame();
                    if (inputForLoadedGame != null) {
                        LambdaCraft loadedGame = new LambdaCraft();
                        TERenderer rend = new TERenderer();
                        rend.initialize(80, 60);

                        TETile[][] lGame = loadedGame.playWithInputSeed(inputForLoadedGame);
                        rend.renderFrame(lGame);
                        startRealTimeGame(loadedGame, rend);
                    } else {
                        System.out.println("ERROR: Could not load game");
                    }
                    return;
                } else {
                    System.exit(0);
                }
            }
        }
    }

    private static String loadGame() {
        try {
            java.util.Scanner scan = new java.util.Scanner(new java.io.File("savedGame.txt"));
            String loadedData = scan.nextLine();
            scan.close();
            return loadedData;
        } catch (Exception e) {
            System.out.println("ERROR: Could not load game");
            e.printStackTrace();
            return null;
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
        //Need a string to store all of the movements
        StringBuilder pastInputs = new StringBuilder();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char input = Character.toUpperCase(StdDraw.nextKeyTyped());
                if ("WASD".indexOf(input) >= 0) {
                    pastInputs.append(input);
                    game.steve.moveAvatar(input);
                } else if (input == ':') {
                    while (!StdDraw.hasNextKeyTyped()) {}
                    char next = Character.toUpperCase(StdDraw.nextKeyTyped());
                    if (next == 'Q') {
                        //Need to implement saving the game
                        saveGame(pastInputs.toString(), game.seed);
                        System.exit(0);
                    }
                }
            }
            rend.renderFrame(game.getWorld());
            startHUD(game);
            StdDraw.pause(10);

        }
    }

    private static void saveGame(String input, long seed) {
        String dataToSave = "N" + seed + "S" + input;
        try {
            java.io.FileWriter file = new java.io.FileWriter("savedGame.txt");
            file.write(dataToSave);
            file.close();
            System.out.println("Saved Game: See you next time!");
        } catch (Exception e) {
            System.out.println("Failed to save game :(");
            e.printStackTrace();
        }
    }

    private static void startHUD(LambdaCraft game) {
        TETile[][] world = game.getWorld();
        int steveX = game.steve.getX();
        int steveY = game.steve.getY();
        TETile steveCurrTile = game.steve.getCurrentTileStandingOn();

        StdDraw.setPenColor(StdDraw.WHITE);
        Font sub = new Font("Pixelify Sans", Font.PLAIN, 18);
        StdDraw.setFont(sub);


        //Implementation of mouse HUD
        int mouseX = (int) StdDraw.mouseX();
        int mouseY = (int) StdDraw.mouseY();

        String currentMouseTile = "N/A";
        if (mouseY >= 0 && mouseY < world[0].length && mouseX >= 0 && mouseX < world.length) {
            TETile mouseTile = world[mouseX][mouseY];
            currentMouseTile = mouseTile.description();
        }

        //Display everything in HUD
        StdDraw.textLeft(1, 59, "Position: (" + steveX + ", " + steveY + ")");
        StdDraw.show();
        StdDraw.textLeft(1, 58, "Current Tile: " + steveCurrTile.description());
        StdDraw.show();
        StdDraw.textLeft(1, 57, "Mouse over: " + currentMouseTile);
        StdDraw.show();
    }
}

