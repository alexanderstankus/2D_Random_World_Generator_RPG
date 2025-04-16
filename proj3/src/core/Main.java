package core;
import tileengine.TERenderer;
import tileengine.TETile;

public class Main {
    public static void main(String[] args) {
        int width = 4;
        int height = 4;
        long seed = 12345L;

        TERenderer ter = new TERenderer();
        ter.initialize(width, height);

        World world = new World(width, height);
        TETile[][] grid = world.getGrid();

        ter.renderFrame(grid);




    }
}
