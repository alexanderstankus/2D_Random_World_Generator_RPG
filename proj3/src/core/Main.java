package core;
import tileengine.TERenderer;
import tileengine.TETile;

public class Main {
    public static void main(String[] args) {
        int width = 50;
        int height = 50;
        long seed = 7577681063841795647L;

        TERenderer ter = new TERenderer();
        ter.initialize(width, height);

        World world = new World(width, height, seed);
        TETile[][] grid = world.getGrid();

        ter.renderFrame(grid);




    }
}
