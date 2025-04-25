package core;
import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import java.awt.*;

public class Avatar {
    private int x;
    private int y;
    private final TETile[][] world;
    private TETile prevTile;

    public Avatar(TETile[][] world) {
        this.world = world;
        placeAvatarRandomly();
    }
    private void placeAvatarRandomly() {
        for (int x = 0; x < world.length; x++) {
            for (int y = 0; y < world[0].length; y++) {
                if (world[x][y] != Tileset.WALL && world[x][y] != Tileset.NOTHING) {
                    this.x = x;
                    this.y = y;
                    prevTile = world[x][y];
                    world[x][y] = Tileset.AVATAR;

                    return;
                }
            }
        }
    }
    public void moveAvatar(char movement) {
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
            world[x][y] = prevTile;
            prevTile = world[movedX][movedY];
            x = movedX;
            y = movedY;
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
    public TETile getPrevTile() { return prevTile; }

}
