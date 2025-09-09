package important.arrays;

import java.util.HashSet;
import java.util.Set;

public class IsMonotonic {

    public static void main(String[] args) {
        System.out.println(isMonotonic(new int[]{1,2,2,3}));
    }

    public static boolean isMonotonic(int[] nums) {
        boolean increasing = true;
        boolean decreasing = true;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                increasing = false;
            }
            if (nums[i] < nums[i + 1]) {
                decreasing = false;
            }
        }

        return increasing || decreasing;
    }
}
