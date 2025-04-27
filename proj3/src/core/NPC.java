package core;
import tileengine.TETile;
import tileengine.Tileset;

public class NPC {
    private int npcX, npcY;
    private final TETile[][] world;

    public NPC(TETile[][] world, Avatar steve) {
        this.world = world;
        randomlyPlaceNPC(steve);
    }

    private void randomlyPlaceNPC(Avatar steve) {
        for (int x = world.length-1; x >= 0; x--) {
            for (int y = world[0].length-1; y >= 0; y--) {
                if (world[x][y] == Tileset.FLOOR) {
                    if (x != steve.getX() || y != steve.getY()) {
                        this.npcY = y;
                        this.npcX = x;
                        world[x][y] = Tileset.NPC;
                        return;
                    }
                }
            }
        }
    }

    public int getNpcX() { return npcX;}
    public int getNpcY() { return npcY;}

}
