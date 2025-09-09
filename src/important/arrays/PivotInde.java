package important.arrays;

public class PivotInde {
    public static int pivotIndex(int[] nums) {
        int i=0,j=nums.length-1;
        int leftSum=0,rightSum=0;
        while(i<nums.length&&j>=0){
            leftSum+=nums[i];
            rightSum+=nums[j];
            if(leftSum==rightSum)
                return i;
            i++;
            j--;
        }
        return -1;
    }

    public static void main(String[] args) {
        int i=pivotIndex(new int[]{1,7,3,6,5,6});
    }
}
