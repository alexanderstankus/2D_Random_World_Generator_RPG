package core;

import tileengine.TETile;
import tileengine.Tileset;

public class RoomGenerator {
    // bottom left of the room
    int x, y;
    // width and length of the box (used to find other coords)
    int w, l;
    private final TETile[][] world;
    public int roomCounter = 0; //keep track of how many rooms we have so we can meet 4 min criteria

    public RoomGenerator(int x, int y, int w, int l, TETile world[][]) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.l = l;

        this.world = world;
    }

    /* check if this room intersect with a different room
    -- can be used for hallway development and to prevent a room
    from being created
     */

    public boolean Intersect(RoomGenerator[] prevRoom) {
        //if intersect returns true, create a new room and add one to room count
        // if false, create a new room, do not add to room count because the rooms are already connected
        for (RoomGenerator room : prevRoom) {
            if (room.x < this.x && this.x < room.x + room.w &&
                    room.y < this.y && this.y < room.y + room.l) {
                //draw room now
                roomDrawer();

        }
        }
        roomDrawer();
        roomCounter++;
        return false;

    }



    public TETile[][] roomDrawer() {
        for (int row = this.y; row < this.y + this.l; row++) {
            for (int col = this.x; col < this.x + this.w; col++) {
                if (row == this.y || row == this.y + this.l) {
                    world[row][col] = Tileset.WALL;
                }else if (col == this.x || col == this.x + this.w) {
                    world[row][col] = Tileset.WALL;
                } else {
                    world[row][col] = Tileset.FLOOR;
                }
            }
        }
        return world;
    }
}
