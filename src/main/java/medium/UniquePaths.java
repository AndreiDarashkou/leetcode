package medium;

//https://leetcode.com/problems/unique-paths
public class UniquePaths {

    public int uniquePaths(int height, int width) {
        if (height == 0 && width == 0) {
            return 0;
        }
        if (height == 1 && width == 1) {
            return 1;
        }
        int[][] maze = new int[width][height];
        for (int x = 0; x < width; x++) {
            maze[x][0] = 1;
        }
        for (int y = 0; y < height; y++) {
            maze[0][y] = 1;
        }

        for (int x = 1; x < width; x++) { //move right
            for (int y = 1; y < height; y++) { //move down
                maze[x][y] = maze[x - 1][y] + maze[x][y - 1];
            }
        }
        return maze[width - 1][height - 1];
    }

    private int unique(int x, int y, int[][] maze) {
        if (y == 0 || x == maze.length - 1) {
            return 1;
        } else {
            return unique(x + 1, y, maze) + unique(x, y - 1, maze);
        }
    }
}
