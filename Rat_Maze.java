public class Rat_Maze{

    // Function to print the solution matrix
    public static void printSolution(int sol[][]) {

        for (int i = 0; i < sol.length; i++) {

            for (int j = 0; j < sol.length; j++) {
                System.out.print(" " + sol[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Function to check whether a cell is safe to visit
    public static boolean isSafe(int maze[][], int x, int y) {

        return (x >= 0 && x < maze.length
                && y >= 0 && y < maze.length
                && maze[x][y] == 1);
    }

    // Main function to solve the maze
    public static boolean solveMaze(int maze[][]) {

        int N = maze.length;

        int sol[][] = new int[N][N];

        if (solveMazeUtil(maze, 0, 0, sol) == false) {

            System.out.print("Solution doesn't exist");
            return false;
        }
        System.out.println("Path exists ");
        printSolution(sol);

        return true;
    }

    // Recursive function using backtracking
    public static boolean solveMazeUtil(int maze[][], int x, int y, int sol[][]) {

        // Base case: Destination reached
        if (x == maze.length - 1
                && y == maze.length - 1
                && maze[x][y] == 1) {

            sol[x][y] = 1;
            return true;
        }

        // Check whether the current cell is safe
        if (isSafe(maze, x, y) == true) {

            // Check whether the cell is already visited
            if (sol[x][y] == 1) {
                return false;
            }

            // Mark the current cell as part of the solution
            sol[x][y] = 1;

            // Try moving Down
            if (solveMazeUtil(maze, x + 1, y, sol)) {
                return true;
            }

            // Try moving Right
            if (solveMazeUtil(maze, x, y + 1, sol)) {
                return true;
            }

            // Backtracking: Unmark the cell if both directions fail
            
            sol[x][y] = 0;
            return false;
            
        }

        return false;
    }

    public static void main(String args[]) {

        int maze[][] = {
                { 1, 0, 0, 0 },
                { 1, 1, 0, 1 },
                { 0, 1, 0, 0 },
                { 1, 1, 1, 1 }
        };

        solveMaze(maze);
    }
}