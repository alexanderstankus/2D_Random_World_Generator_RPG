package core;
import tileengine.TETile;
import tileengine.Tileset;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class Avatar {
    private int x;
    private int y;
    private final TETile[][] world;
    private TETile currentTileStandingOn;

    public Avatar(TETile[][] world) {
        this.world = world;
        placeAvatarRandomly();
    }
    private void placeAvatarRandomly() {
        for (int x = 0; x < world.length; x++) {
            for (int y = 0; y < world[0].length; y++) {
                if (world[x][y] == Tileset.FLOOR) {
                    this.x = x;
                    this.y = y;
                    currentTileStandingOn = world[x][y];
                    world[x][y] = Tileset.AVATAR;
                    return;
                }
            }
        }
    }
    public void moveAvatar(char movement) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        BackgroundSound audio = new BackgroundSound();
        audio.movementPlayer("audioFiles/movementAudio.wav");
        int movedX = x;
        int movedY = y;

        if (movement == 'W') {
            movedY += 1;
        } else if (movement == 'S') {
            movedY -= 1;
        } else if (movement == 'A') {
            movedX -= 1;
        } else {
            movedX += 1;
        }
        //Need to determine if movement was valid
        if (isValidMove(movedX, movedY)) {
            world[x][y] = Tileset.FLOOR;
            x = movedX;
            y = movedY;
            currentTileStandingOn = world[x][y];
            world[x][y] = Tileset.AVATAR;
        }
    }

    public boolean isValidMove(int movedX, int movedY) {
        boolean xValid = movedX >= 0 && movedX < world.length;
        boolean yValid = movedY >= 0 && movedY < world[0].length;
        boolean notWall = world[movedX][movedY] == Tileset.FLOOR;
        return xValid && yValid && notWall;
    }

    public int getY() {
        return y;
    }
    public int getX() {
        return x;
    }
    public TETile getCurrentTileStandingOn() { return currentTileStandingOn; }
}
