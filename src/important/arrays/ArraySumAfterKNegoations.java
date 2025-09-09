package important.arrays;

import java.util.Arrays;

public class ArraySumAfterKNegoations {

    public static int largestSumAfterKNegations(int[] nums, int k) {
        int maxSum=0;
        Arrays.sort(nums);
        System.out.println(nums);
        for (int i=0;i<nums.length&&k>0;i++){
            if(nums[i]<0){
                nums[i]=Math.abs(nums[i]);
                k--;
            }
            else{
                break;
            }
        }
        Arrays.sort(nums);

        if(k>0){
            if(k%2==0)
            nums[0]=Math.abs(nums[0]);
            else
                nums[0]=-nums[0];
        }

        for (int i=0;i<nums.length;i++){
            maxSum+=nums[i];
        }

        return maxSum;
    }

    public static void main(String[] args) {
        largestSumAfterKNegations(new int[]{4,2,3},1);
    }
}
