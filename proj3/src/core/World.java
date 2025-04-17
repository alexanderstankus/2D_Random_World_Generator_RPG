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
    private final TETile[][] grid;
    ArrayList<TETile> floorTypes = new ArrayList<TETile>();
    private final List<RoomGenerator> rooms = new ArrayList<>();
    private final Random rand = new Random();


    public World(int width, int length, long seed) {
        this.WIDTH = width;
        this.LENGTH = length;
        this.grid = new TETile[WIDTH][LENGTH];
        this.rand = new Random(seed);

        generateBlankGrid();
        generateRandomRooms(); //will implement
        connectRoomsByCenter(); //will implement

    }

    //Helper Methods


    private void generateBlankGrid() {
        //Initalize all tiles to black
        for(int row = 0; row < WIDTH; row++) {
            for(int col = 0; col < LENGTH; col++) {
                grid[row][col] = Tileset.NOTHING;
            }
        }
    }


    private void generateRandomRooms(int numRooms) {
        //Will generate random rectangular rooms, determine of the newly generated
        //random room intersects/overlaps with any other rooms
        //If not, then we draw new room and add it to rooms list
        boolean isOverlapping = false;
        for(int i = 0; i < numRooms; i++) {
            int width = rand.nextInt();
            int length = rand.nextInt();
            int x = rand.nextInt(WIDTH);
            int y = rand.nextInt(LENGTH);

            //Create new room with random dimensions
            RoomGenerator newRandomRoom = new RoomGenerator(width, length, x, y, grid);

            //Need to check if new room generated overlaps with any
            //previously created rooms
            for(int r = 0; r < rooms.length(); r++) {
                RoomGenerator currRoom = rooms.get(r);
                if (newRandomRoom.Intersect(currRoom)) {
                    isOverlapping = true;
                    break;
                }
            }
            //Outside loop, check is overlapped is false, if so
            //add new room to rooms list
            if (!isOverlapping) {
                this.rooms.add(newRandomRoom);
                newRandomRoom.roomDrawer();
            }
        }
    }
    private void roomHallGenerator() {
        floorTypes.add(Tileset.FLOOR);
        floorTypes.add(Tileset.WALL);
        floorTypes.add(Tileset.NOTHING);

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
