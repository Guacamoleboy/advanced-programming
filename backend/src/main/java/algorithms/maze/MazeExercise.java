package algorithms.maze;

import portfolioFour.MazeData;
import portfolioFour.MazePrinter;
import portfolioFour.MazeSolver;

public class MazeExercise {
    static final int N = 6;

    static int[][] maze = MazeData.createMaze();

    static int[][] path = new int[N][N];

    public static void main(String[] args) {
        path = new int[N][N];
        if (solveMaze(0, 0)) {
            printPath();
        } else {
            System.out.println("No path found.");
        }
    }

    static boolean solveMaze(int row, int col) {
        return new MazeSolver().solveMaze(maze, path, row, col);
    }

    static void printPath() {
        new MazePrinter().print(path);
    }
}
