package portfolioFour;

public class MazeData {

    // Attributes

    // _________________________________________________________________________________________________________________

    public static int[][] createMaze() {

        return new int[][]{
                {1, 0, 1, 1, 1, 0},
                {1, 1, 1, 0, 1, 0},
                {0, 0, 1, 0, 1, 1},
                {0, 1, 1, 1, 0, 1},
                {0, 1, 0, 0, 0, 1},
                {0, 1, 1, 1, 1, MazeSolver.GOAL}
        };

    }

}
