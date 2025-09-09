package important.arrays;

public class PivotIndexx {

    public static int pivotIndex(int[] nums) {
        int i=0;
        int leftSum=0,rightSum=0;
        while(i<nums.length){
            rightSum+=nums[i++];
        }
        for(int j=0;j<nums.length;j++){
            int value=nums[j];
            rightSum-=value;
            if(leftSum==rightSum)
                return j;
            leftSum+=nums[j];
        }
        return -1;
    }

    public static void main(String[] args) {
        int index=pivotIndex(new int[]{1,7,3,6,5,6});
        System.out.println("hell");
    }
}
