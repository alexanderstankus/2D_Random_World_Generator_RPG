package core;

import tileengine.TETile;
import tileengine.Tileset;
import tileengine.TERenderer;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class LambdaCraft {
    private TETile[][] world;
    private World generateWorld;
    private int avatarX, avatarY;
    public long seed;
    public Avatar steve;
    public NPC npc;

    //helper method from main to create world with inputted seed
    public TETile[][] playWithInputSeed(String inputSeed) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        inputSeed = inputSeed.toUpperCase();

        if (inputSeed.startsWith("N")) {
            int sIndex = inputSeed.indexOf('S');
            String seedString = inputSeed.substring(1, sIndex);
            seed = Long.parseLong(seedString);
            generateWorld = new World(80, 60, seed);
            world = generateWorld.getGrid();

            // Place avatar randomly on floor
            steve = new Avatar(world);
            npc = new NPC(world, steve);

            // Process remaining commands
            for (int i = sIndex + 1; i < inputSeed.length(); i++) {
                char command = inputSeed.charAt(i);
                steve.moveAvatar(command);
            }
        }
        return world;
    }
    public TETile[][] getWorld() {
        return world;
    }
}


