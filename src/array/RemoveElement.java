package array;

public class RemoveElement {
        public int removeElement(int[] nums, int val) {
            int k = 0; // This keeps track of the next position to place a valid number.
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] != val) {
                    nums[k] = nums[i]; // Place the non-val element at position k.
                    k++;
                }
            }
            return k; // k represents the number of valid elements in nums.

    }


    public static void main(String[] args) {
        RemoveElement obj=new RemoveElement();
        int[] nums={3,2,2,3};
        int val=3;
        System.out.println(obj.removeElement(nums,val));
    }
}
