package array;

public class RotateArray {

        public static void rotate(int[] nums, int k) {
            for(int i=0;i<k;i++) {
                for (int j = 0; j < nums.length; j++) {
                    if (j == nums.length - 1)
                        nums[0] = nums[j];
                    else{
                        int temp = nums[j + 1];
                        nums[j + 1] = nums[j];
                    }
                }
            }
    }

    public static void main(String[] args) {
        rotate(new int[]{1,2,3,4,5,6,7},3);
    }
}
