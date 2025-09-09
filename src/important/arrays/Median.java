package important.arrays;

public class Median {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int []nums3=new int[nums1.length+nums2.length];
        int i=0,j=0,k=0;
        while(i<nums1.length&&j<nums2.length){
            if(nums1[i]>nums2[j]){
                nums3[k++]=nums2[j++];
            }
            else{
                nums3[k++]=nums1[i++];
            }
        }
        while(j<nums2.length){
            nums3[k++]=nums2[j++];
        }
        while(i<nums1.length){
            nums3[k++]=nums1[i++];
        }
        double result=0.0;
        if(k%2==0){
            int x=k/2;
            result=(nums3[x]+nums3[x-1])/2;
        }
        else{
            int y=k/2;
            result=nums3[y];
        }
        return result;
    }

    public static void main(String[] args) {
        double d=findMedianSortedArrays(new int[]{1,3},new int[]{2,4});
    }
}
