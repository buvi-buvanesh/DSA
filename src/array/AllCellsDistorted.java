package array;

import java.util.ArrayList;
import java.util.List;

public class AllCellsDistorted {

    public static int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        // List to store the cells
        List<int[]> cells = new ArrayList<>();

        // Populate the list with all coordinates
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                cells.add(new int[]{i, j});
            }
        }

        // Sort the cells by Manhattan distance from (rCenter, cCenter)
        cells.sort((a, b) -> {
            int distA = Math.abs(a[0] - rCenter) + Math.abs(a[1] - cCenter);
            int distB = Math.abs(b[0] - rCenter) + Math.abs(b[1] - cCenter);
            return Integer.compare(distA, distB);
        });

        // Convert the list to a 2D array and return
        return cells.toArray(new int[cells.size()][]);
    }

    public static void main(String[] args) {
        // Example input
        int rows = 3;
        int cols = 3;
        int rCenter = 1;
        int cCenter = 1;

        // Call the method and get the result
        int[][] result =allCellsDistOrder(rows, cols, rCenter, cCenter);

    }
}
