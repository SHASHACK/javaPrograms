package coding;

import java.util.*;

public class FindTotalRows {
    public static void main(String[] args) {

    }
    int shortesrt(){
        int grid[][] = new int[0][0];
        if (grid[0][0] == 1) {
            return -1;
        }

        // Get the size of the grid
        int n = grid.length;

        // Mark the starting cell as visited by setting it to 1
        grid[0][0] = 1;

        // Initialize a queue to hold the cells to be visited
        Deque<int[]> queue = new ArrayDeque<>();

        // Start from the top-left corner (0, 0)
        queue.offer(new int[] {0, 0});

        // Variable to keep track of the number of steps taken
        for (int steps = 1; !queue.isEmpty(); ++steps) {
            // Process cells level by level
            for (int k = queue.size(); k > 0; --k) {
                // Poll the current cell from the queue
                int[] cell = queue.poll();
                int i = cell[0], j = cell[1];

                // If we have reached the bottom-right corner, return the number of steps
                if (i == n - 1 && j == n - 1) {
                    return steps;
                }

                // Explore all 8 directions from the current cell
                for (int x = i - 1; x <= i + 1; ++x) {
                    for (int y = j - 1; y <= j + 1; ++y) {
                        // Check for valid cell coordinates and if the cell is not blocked
                        if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 0) {
                            // Mark the cell as visited
                            grid[x][y] = 1;

                            // Add the cell to the queue to explore its neighbors later
                            queue.offer(new int[] {x, y});
                        }
                    }
                }
            }
        }

        // If the goal was not reached, return -1
        return -1;
    }
}
