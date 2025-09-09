package array;

import java.util.Arrays;

public class DuplicateZeros {
    public static void duplicateZeros(int[] arr) {
        int zeros = 0;
        int n = arr.length;

        // Count the number of zeros in the array
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                zeros++;
            }
        }

        // Work backward to shift and duplicate zeros in place
        for (int i = n - 1, j = n + zeros - 1; i >= 0; i--, j--) {
            if (j < n) {
                arr[j] = arr[i]; // Shift element
            }
            if (arr[i] == 0) {
                j--;
                if (j < n) {
                    arr[j] = 0; // Duplicate zero
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 3, 0, 4, 5, 0};
        duplicateZeros(arr);
        System.out.println(Arrays.toString(arr)); // Output: [1, 0, 0, 2, 3, 0, 0, 4]
    }
}
