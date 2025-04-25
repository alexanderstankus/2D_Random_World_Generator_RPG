package core;

import tileengine.TETile;
import tileengine.Tileset;

import java.util.ArrayList;

public class RoomGenerator {
    // bottom left of the room
    int x, y;
    // width and length of the box (used to find other coords)
    int w, h;
    private TETile[][] world;
    public int roomCounter = 0;//keep track of how many rooms we have so we can meet 4 min criteria
    public Boolean intersect = false;
    int endX;
    int endY;

    public RoomGenerator(int x, int y, int w, int h, TETile[][] world) {

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.endX = x + w;
        this.endY = y + h;

        this.world = world;
    }

    /* check if this room intersect with a different room
    -- can be used for hallway development and to prevent a room
    from being created
     */

    public boolean Intersect(ArrayList<RoomGenerator> prevRoom) {
        //if intersect returns true, create a new room and add one to room count
        // if false, create a new room, do not add to room count because the rooms are already connected
        for (RoomGenerator room : prevRoom) {
            if (this.x < room.endX+1 && this.endX+1 > room.x &&
                    this.y < room.endY+1 && this.endY+1 > room.y) {
                //draw room now
                intersect = true;

            }
        }
        if (!intersect) {
            roomCounter++;
        }
        return intersect;

    }


    public TETile[][] roomDrawer() {
        // + 1 and - 1 to make sure that the room's edges are not the edges of the board
        //draw room
        for (int row = this.x + 1; row < this.endX - 1; row++) {
            for (int col = this.y + 1; col < this.endY - 1; col++) {
                //fills in floors
                world[row][col] = Tileset.FLOOR;
            }
        }
        for (int row = this.x; row < this.endX; row++) {
            for (int col = this.y; col < this.endY; col++) {
                boolean isRoomEdge = (row == this.x || row == this.endX - 1 ||
                        col == this.y || col == this.endY - 1);
                boolean isNothing = world[row][col] == Tileset.NOTHING;

                if (isRoomEdge && isNothing) {
                    world[row][col] = Tileset.WALL;
                }
            }
        }
        return world;
    }

    //Helper methods for hallway generation
    public int getCenterX() {
        return x + w / 2;
    }

    public int getCenterY() {
        return y + h / 2;
    }


}

