package core;
import tileengine.TERenderer;
import tileengine.TETile;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int width = 100;
        int height = 100;
        long seed = 12345L;
        Random random = new Random();

        TERenderer ter = new TERenderer();
        ter.initialize(width, height);

        World world = new World(width, height);
        TETile[][] grid = world.getGrid();

        ter.renderFrame(grid);

        }




    }
}
