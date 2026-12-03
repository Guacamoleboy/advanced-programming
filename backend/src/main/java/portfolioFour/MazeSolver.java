package portfolioFour;

// Learning
// ________
//
// maze: 1 = open, 0 = wall, 3 = goal. path: 1 = part of the current route.
// Backtracking = Try a direction, then undo the choice if it leads nowhere.
// First route found. Not necessarily the shortest one.

public class MazeSolver {

    // Attributes
    static final int GOAL = 3;

    // _________________________________________________________________________________________________________________

    public boolean solveMaze(int[][] maze, int[][] path, int row, int column) {

        if (row < 0 || row >= maze.length || column < 0 || column >= maze[row].length) {
            return false;
        }

        int cell = maze[row][column];
        if ((cell != 1 && cell != GOAL) || path[row][column] == 1) {
            return false;
        }

        path[row][column] = 1;
        if (cell == GOAL) {
            return true;
        }

        // Try down, right, up, left. Stop when one direction reaches the goal.
        if (solveMaze(maze, path, row + 1, column)
                || solveMaze(maze, path, row, column + 1)
                || solveMaze(maze, path, row - 1, column)
                || solveMaze(maze, path, row, column - 1)) {
            return true;
        }

        // Dead end. Remove this cell from the path before going back.
        path[row][column] = 0;
        return false;

    }

}
