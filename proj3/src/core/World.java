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
    ArrayList<TETile> floorTypes = new ArrayList<TETile>();
    Random random = new Random();

    public World(int width, int length) {
        this.WIDTH = width;
        this.LENGTH = length;
        grid = new TETile[WIDTH][LENGTH];
        generateBlankGrid();

    }

    //Initalize all tiles to black
    private void generateBlankGrid() {
        for(int row = 0; row < WIDTH; row++) {
            for(int col = 0; col < LENGTH; col++) {
                grid[row][col] = Tileset.NOTHING;
            }
        }
    }
private void roomHallGenerator() {
    floorTypes.add(Tileset.FLOOR);
    floorTypes.add(Tileset.WALL);
    floorTypes.add(Tileset.NOTHING);
    //create 4 rooms
    for (int i = 0; i < 5; i++) {
        new RoomGenerator(random.nextInt(95 - 5 + 1) + 5,
                random.nextInt(95 - 5 + 1) + 5,
                random.nextInt(5 - 3 + 1) + 3,
                random.nextInt(5 - 3 + 1) + 3, grid);

    //Randomly insert other tiles into grid
    Random tile = new Random();
    for (int row = 0; row < WIDTH; row++) {
        for (int col = 0; col < LENGTH; col++) {
            int nextTile = tile.nextInt(floorTypes.size());
            grid[row][col] = floorTypes.get(nextTile);
        }
    }
}




}
