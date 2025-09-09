package important.arrays;

import java.util.Arrays;

public class SorterSquares {

    public static void main(String[] args) {
        int []fix=sortedSquares(new int[]{-7,-3,2,3,11});
        System.out.println(fix);
    }

//    public static int[] sortedSquares(int[] nums) {
//         return Arrays.stream(nums).map(num->num*num).sorted().toArray();
//    }

    public static int[] sortedSquares(int[] nums) {
        int[] ans = new int[nums.length];
        if (nums.length == 0) {
            return ans;
        }
        int left = 0, right = nums.length - 1;
        for (int i = ans.length - 1; i >= 0; i--) {
            if (Math.abs(nums[left]) < Math.abs(nums[right])) {
                ans[i] = nums[right] * nums[right];
                right--;
            }
            else {
                ans[i] = nums[left] * nums[left];
                left++;
            }
        }
        return ans;
    }
}
