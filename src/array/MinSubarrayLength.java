package array;

public class MinSubarrayLength {

    public static void main(String[] args) {
        int result=minSubArrayLen(7,new int[]{2,3,1,2,4,3});
    }
        public static int minSubArrayLen(int target, int[] nums) {
            int size = Integer.MAX_VALUE; // Initialize to a large value
            int sum = 0; // To track the current window sum
            int start = 0; // Start pointer for the sliding window

            for (int end = 0; end < nums.length; end++) {
                sum += nums[end]; // Expand the window by adding the current element

                // Shrink the window as long as the sum is greater than or equal to the target
                while (sum >= target) {
                    size = Math.min(size, end - start + 1); // Update the minimal size
                    sum -= nums[start]; // Remove the element at the start of the window
                    start++; // Move the start pointer forward
                }
            }

            return size == Integer.MAX_VALUE ? 0 : size; // Return 0 if no valid subarray is found
        }


}
