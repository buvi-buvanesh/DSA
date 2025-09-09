package important.arrays;

import java.util.HashMap;
import java.util.Map;

public class EqualPairs {

    private int rowHash(int[] row) {
        int hash = 0;
        for (int i : row) {
            hash = i + hash * 5;
        }
        return hash;
    }

    private int colHash(int[][] grid, int col) {
        int hash = 0;
        for (int row = 0; row < grid.length; row++) {
            hash = grid[row][col] + hash * 5;
        }
        return hash;
    }

    public  int equalPairs(int[][] grid) {
        HashMap<Integer, Integer> rows = new HashMap<>();
        for (int[] row : grid) {
            int hash = rowHash(row);
            rows.put(hash, rows.getOrDefault(hash, 0) + 1);
        }

        int count = 0;
        int n = grid.length;

        for (int col = 0; col < n; col++) {
            int hash = colHash(grid, col);
            count += rows.getOrDefault(hash, 0);
        }

        return count;
    }
    public static void main(String[] args) {
        int[][] arr = {
                {3,2, 1},
                {1,7,6},
                {2,7,7}
        };
//        int[][] arr = {
//                {13,13},
//                {13,13}
//        };
          EqualPairs equalPairs=new EqualPairs();

        int count=equalPairs.equalPairs(arr);
        System.out.println(count);
    }
}
