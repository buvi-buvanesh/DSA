package array;

public class ProductArray {
    public static int[] productExceptSelf(int[] nums) {
        int answer[]=new int[nums.length];
        int mul=1;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=0)
                mul*=nums[j];
        }
        for(int i=0;i<nums.length;i++){

        }
        return answer;
    }

    public static void main(String[] args) {
     productExceptSelf(new int[]{-1,1,0,-3,3});
    }
}
