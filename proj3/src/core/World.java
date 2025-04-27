package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.awt.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

//World Generation Class
public class World {
    //Instance Variables
    private final int WIDTH;
    private final int LENGTH;
    private final TETile[][] grid;
    ArrayList<TETile> floorTypes = new ArrayList<TETile>();
    private final ArrayList<RoomGenerator> rooms = new ArrayList<>();
    private Random rand = new Random();


    public World(int width, int length, long seed) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        this.WIDTH = width;
        this.LENGTH = length;
        this.grid = new TETile[WIDTH][LENGTH];
        this.rand = new Random(seed);

        generateBlankGrid();
        generateRandomRooms(18); //will implement
        connectRoomsByCenter(); //will implement

    }

    //Helper Methods


    private void generateBlankGrid() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        //Initalize all tiles to black
        for(int row = 0; row < WIDTH; row++) {
            for(int col = 0; col < LENGTH; col++) {
                grid[row][col] = Tileset.NOTHING;
            }
        }
        BackgroundSound.Stop();
        BackgroundSound audio = new BackgroundSound();
        audio.menuPlayer("audioFiles/gamePlay.wav");
    }


    private void generateRandomRooms(int numRooms) {
        int minSize = 5;
        int maxSize = 10;
        //Will generate random rectangular rooms, determine of the newly generated
        //random room intersects/overlaps with any other rooms
        //If not, then we draw new room and add it to rooms list
        for(int i = 0; i < numRooms; i++) {
            boolean isOverlapping = false;
            int w = rand.nextInt(maxSize - minSize) + minSize;
            int l = rand.nextInt(maxSize - minSize) + minSize;
            int x = rand.nextInt(WIDTH-w-2)+1;
            int y = rand.nextInt(LENGTH-l-2)+1;

            //Create new room with random dimensions
            RoomGenerator newRandomRoom = new RoomGenerator(x, y, w, l, grid);

            //Need to check if new room generated overlaps with any
            //previously created rooms

            if(newRandomRoom.Intersect(rooms)) {
                isOverlapping = true;
            }
            //Outside loop, check is overlapped is false, if so
            //add new room to rooms list
            if(!isOverlapping) {
                this.rooms.add(newRandomRoom);
                newRandomRoom.roomDrawer();
            }
        }
    }
    private void connectRoomsByCenter() {
        for (int i = 1; i < rooms.size(); i++) {
            RoomGenerator currRoom = rooms.get(i);
            RoomGenerator prevRoom = rooms.get(i - 1);

            //Need to find the center coordinates of each room
            int prevX = prevRoom.getCenterX();
            int prevY = prevRoom.getCenterY();
            int currX = currRoom.getCenterX();
            int currY = currRoom.getCenterY();

            //To ensure randomness, we use random boolean
            //to determine order in which we connect rooms
            //Either vertical first -> horizontal or vice-versa

            if(this.rand.nextBoolean()) {
                createHorizontalHallway(prevX, currX, prevY);
                createVerticalHallway(prevY, currY, currX);
            } else { //do other way
                createVerticalHallway(prevY, currY, currX);
                createHorizontalHallway(prevX, currX, prevY);
            }

            //Need to make entrance for hallway
            createHole(prevX, prevY);
            createHole(currX, currY);
        }
    }
    private void createHole(int x, int y) {
        // Only break walls if we're on a wall
        if (grid[x][y] == Tileset.WALL) {
            grid[x][y] = Tileset.FLOOR;
            return;
        }

        // Try all surrounding tiles to open a door into the room
        int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        for (int[] dir : directions) {
            int dx = x + dir[0];
            int dy = y + dir[1];
            if (dx >= 0 && dx < WIDTH && dy >= 0 && dy < LENGTH) {
                if (grid[dx][dy] == Tileset.WALL) {
                    grid[dx][dy] = Tileset.FLOOR;
                    break;
                }
            }
        }
    }
    private void createHorizontalHallway(int prevX, int currX, int prevY) {
        int x = Math.min(prevX, currX);
        int max = Math.max(prevX, currX);
        for (; x <= max; x++) {
            if (grid[x][prevY] == Tileset.NOTHING) {
                grid[x][prevY] = Tileset.FLOOR;
            } else if(grid[x][prevY] == Tileset.WALL) {
                grid[x][prevY] = Tileset.FLOOR;
            }
            //Place Walls around hallways
            if(grid[x][prevY+1] == Tileset.NOTHING
                    && prevY + 1 < LENGTH) {
                grid[x][prevY+1] = Tileset.WALL;
            }
            if(grid[x][prevY-1] == Tileset.NOTHING
                    && prevY - 1 >= 0) {
                grid[x][prevY-1] = Tileset.WALL;
            }
        }



    }
    private void createVerticalHallway(int prevY, int currY, int prevX) {
        int y = Math.min(prevY, currY);
        int max = Math.max(prevY, currY);
        for(; y <= max; y++) {
            if (grid[prevX][y] == Tileset.NOTHING) {
                grid[prevX][y] = Tileset.FLOOR;
            } else if (grid[prevX][y] == Tileset.WALL) {
                grid[prevX][y] = Tileset.FLOOR;
            }
            //Place Walls around hallways
            if(grid[prevX + 1][y] == Tileset.NOTHING
                    && prevX + 1 < WIDTH) {
                grid[prevX+1][y] = Tileset.WALL;
            }
            if(grid[prevX-1][y] == Tileset.NOTHING
                    && prevX - 1 >= 0) {
                grid[prevX-1][y] = Tileset.WALL;
            }
        }
    }


    public TETile[][] getGrid() {
        //Helper method to return our World to that Main.java can render it
        return grid;
    }
}
