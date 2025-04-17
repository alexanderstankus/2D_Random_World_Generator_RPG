package core;

import tileengine.TETile;
import tileengine.Tileset;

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

    public void Intersect(RoomGenerator[] prevRoom) {
        //if intersect returns true, create a new room and add one to room count
        // if false, create a new room, do not add to room count because the rooms are already connected
        for (RoomGenerator room : prevRoom) {
            if (room.x < this.x && this.x < room.x + room.w &&
                    room.y < this.y && this.y < room.y + room.h) {
                //draw room now
                intersect = true;
                roomDrawer();

            }
        }
        if (!intersect) {
            roomDrawer();
            roomCounter++;
        }

    }


    public TETile[][] roomDrawer() {
        // + 1 and - 1 to make sure that the room's edges are not the edges of the board
        //draw room
        for (int row = this.y + 1; row < this.endY - 1; row++) {
            for (int col = this.x + 1; col < this.endX - 1; col++) {
                //fills in floors
                world[row][col] = Tileset.FLOOR;
            }
        }
        for (int row = this.y; row < this.endY; row++) {
            for (int col = this.x; col < this.endX; col++) {
                boolean isRoomEdge = (col == this.x || col == this.endX - 1 ||
                        row == this.y || row == this.endY - 1);
                boolean isNothing = world[col][row] == Tileset.NOTHING;

                if (isRoomEdge && isNothing) {
                    world[col][row] = Tileset.WALL;
                }
            }
        }


        return world;
    }


}

