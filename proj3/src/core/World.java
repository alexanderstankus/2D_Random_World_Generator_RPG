package core;

import tileengine.TETile;
import tileengine.Tileset;
import java.util.Random;

//World Generation Class
public class World extends TETile, Tileset {
    //Instance Variables
    private final int WIDTH;
    private final int LENGTH;
    TETile[][] grid;
    TETile[] floorTypes;



    this.grid = new TETile[WIDTH][LENGTH];

    //Initalize all tiles to black
    for(int row = 0; row < WIDTH; row++) {
        for(int col = 0; col < LENGTH; col++) {
            grid[row][col] = Tileset.NOTHING;
        }
    }

    //Randomly insert other tiles into grid
    floorTypes = [Tileset.FLOOR, Tileset.WALL, Tileset.NOTHING];
    Random tile = new Random();
    int nextTile = tile.nextInt(floorType.length);
    for(int row = 0; row < WIDTH; row++) {
        for (int col = 0; col < LENGTH; col++) {
            grid[row][col] = floorTypes[nextTile];
        }
    }



}
