package core;

import tileengine.TETile;
import tileengine.Tileset;

public interface Movement {
    int[][] currPos = new int[0][];
    TETile[][] updatedPos = new TETile[0][];
    int currX;
    int currY;

     default TETile[][] moveLeft(int x, int y) {
        currX = x;
        currY = y;
        updatedPos = new TETile[x-1][y];
        return updatedPos;
    }
     default TETile[][] moveRight(int x, int y) {
        currX = x;
        currY = y;
        updatedPos = new TETile[x+1][y];
        return updatedPos;
    }
     default TETile[][] moveUp(int x, int y) {
        currX = x;
        currY = y;
        updatedPos = new TETile[x][y+1];
        return updatedPos;
    }
    default TETile[][] moveDown(int x, int y) {
        currX = x;
        currY = y;
        updatedPos = new TETile[x][y-1];
        return updatedPos;
    }
}
