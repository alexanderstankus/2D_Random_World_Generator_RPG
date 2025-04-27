package core;
import edu.princeton.cs.algs4.StdDraw;
import net.sf.saxon.expr.ItemFilter;
import tileengine.TERenderer;
import tileengine.TETile;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.awt.*;
import java.io.IOException;

public class Main {
    private static final String[][] DIALOGUES = {
            {"Greetings, steve! How can I help you?", "I am looking for an adventure!", "I want nothing to do with you."},
            {"Beware the darkness ahead.", "Thanks for the warning!", "I fear nothing!"},
            {"The ruins whisper secrets to those who listen.", "Tell me more.", "I have no time for stories."},
            {"Many have tried, few have succeeded.", "I'm ready to face the challenge!", "Maybe another day."},
            {"These lands are cursed.", "How can I lift the curse?", "I laugh in the face of curses!"},
            {"You must travel back to your exact starting position, hope you remembered it ;)", "omw!", "Nah, I'll just let it be."}
    };
    private static int dialogueIndex = 0;
    public static BackgroundSound audio;
    public static void main(String[] args) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        displayMenu();
    }

    //helper methods - will need to one to display the menu
    //and another to then start up the game

    public static void displayMenu() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        int canvasWidth = 80;
        int canvasHeight = 60;

        StdDraw.setCanvasSize(canvasWidth * 12, canvasHeight * 12);
        StdDraw.setXscale(0, canvasWidth);
        StdDraw.setYscale(0, canvasHeight);
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.enableDoubleBuffering();

        createMenuScreen();

    }

    public static void createMenuScreen() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        // add music
        audio = new BackgroundSound();
        audio.menuPlayer("audioFiles/mainMenu.wav");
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

    private static void getInputSeed() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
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

    public static void startRealTimeGame(LambdaCraft game, TERenderer rend) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        //Need a string to store all of the movements
        StringBuilder pastInputs = new StringBuilder();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char input = Character.toUpperCase(StdDraw.nextKeyTyped());
                if ("WASD".indexOf(input) >= 0) {
                    pastInputs.append(input);
                    game.steve.moveAvatar(input);

                    //Check if player is within one block radius of
                    //NPC
                    if (playerWithinRadiusNPC(game.steve, game.npc)) {
                        generateDialogue(game);
                    }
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

    private static boolean playerWithinRadiusNPC(Avatar steve, NPC npc) {
        int x = Math.abs(steve.getX() - npc.getNpcX());
        int y = Math.abs(steve.getY() - npc.getNpcY());

        return x <= 1 && y <= 1;
    }

    private static void generateDialogue(LambdaCraft game) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        BackgroundSound audio = new BackgroundSound();
        audio.movementPlayer("audioFiles/npc.wav");
        StdDraw.clear(Color.BLACK);
        StdDraw.enableDoubleBuffering();

        //Basic Dialogue before gpt
        String[] selectedDialogue = DIALOGUES[dialogueIndex];
        String npcFirstLine = selectedDialogue[0];
        String steveFirstOption = "1 - " + selectedDialogue[1];
        String steveSecondOption = "2 - " + selectedDialogue[2];

        while (true) {
            StdDraw.clear(Color.BLACK);
            StdDraw.setPenColor(StdDraw.WHITE);
            Font dialogue = new Font("Courier New", Font.PLAIN, 20);
            StdDraw.setFont(dialogue);

            StdDraw.text(40, 40, npcFirstLine);
            StdDraw.text(40, 35, steveFirstOption);
            StdDraw.text(40, 33, steveSecondOption);

            StdDraw.show();

            //Get User input
            if (StdDraw.hasNextKeyTyped()) {
                char input = StdDraw.nextKeyTyped();
                if (input == '1') {
                    getDialouge("You chose: " + selectedDialogue[1], game);
                    break;
                } else if (input == '2') {
                    getDialouge("You chose: " + selectedDialogue[2], game);
                    break;
                }
            }
            StdDraw.pause(20);
        }
        dialogueIndex++;
        if (dialogueIndex >= DIALOGUES.length) {
            dialogueIndex = DIALOGUES.length - 1;
        }
    }

    private static void getDialouge(String text, LambdaCraft game) {
        StdDraw.clear(Color.BLACK);
        StdDraw.setPenColor(Color.WHITE);
        Font dialogue = new Font("Courier New", Font.PLAIN, 20);
        StdDraw.setFont(dialogue);

        StdDraw.text(40, 35, text);
        StdDraw.show();
        StdDraw.pause(1500);

    }
}

