package core;

import tileengine.TETile;
import tileengine.Tileset;

import java.util.ArrayList;
import java.util.Random;

//World Generation Class
public class World {
    //Instance Variables
    private final int WIDTH;
    private final int LENGTH;
    TETile[][] grid;
    ArrayList<TETile> floorTypes = new ArrayList<>();

    public World(int width, int length) {
        this.WIDTH = width;
        this.LENGTH = length;
        grid = new TETile[WIDTH][LENGTH];
    }

    //Initalize all tiles to black
    private void generateBlankGrid() {
        for(int row = 0; row < WIDTH; row++) {
            for(int col = 0; col < LENGTH; col++) {
                grid[row][col] = Tileset.NOTHING;
            }
        }
    }

    floorTypes.(Tileset.FLOOR);

    //Randomly insert other tiles into grid
        floorTypes = [Tileset.FLOOR, Tileset.WALL, Tileset.NOTHING];
    Random tile = new Random();
    for (int row = 0; row < WIDTH; row++) {
        for (int col = 0; col < LENGTH; col++) {
            int nextTile = tile.nextInt(floorTypes.length);
            grid[row][col] = floorTypes[nextTile];
        }
    }




}
