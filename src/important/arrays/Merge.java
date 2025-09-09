package important.arrays;

class Merge {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=0,j=0,x=0;
        int []nums=new int[nums1.length];
        if(n!=0){
            while(i<nums1.length && j<nums2.length){
                if(nums1[i]>nums2[j] ||nums1[i]==0){
                    nums[x++]=nums2[j++];
                }
                else{
                    nums[x++]=nums1[i++];
                }
            }

            while(i<nums1.length&& x<nums.length){
                nums[x++]=nums1[i++];
            }
            while(j<nums2.length){
                nums[x++]=nums2[j++];
            }
            for (int a=0;a<nums.length;a++){
                nums1[a]=nums[a];
            }
        }
    }

    public static void main(String[] args) {
        Merge m=new Merge();
        m.merge(new int[]{2, 0},1,new int[]{1},1);
    }
}