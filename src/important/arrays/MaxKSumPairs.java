package important.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaxKSumPairs {

    public static int maxOperations(int[] nums, int k) {
        int left=0;
        int right=nums.length-1;
        Arrays.sort(nums);

        int opcount=0;

        while(left<right){
            if(nums[left]+nums[right]<k){
                left++;
            }
            else if(nums[left]+nums[right]>k){
                right--;
            }
            else{                          //when sum==k
                left++;
                right--;
                opcount++;
            }
        }
        return opcount;
    }
    public static void main(String[] args) {
        int count=maxOperations(new int[]{3,1,3,4,3},6);
        System.out.println(count);
    }
}
