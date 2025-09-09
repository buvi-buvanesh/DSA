package array;

import java.util.Arrays;

public class PlusOne {

    public static int[] plusOne(int[] digits) {
        String s="";
        for (int i = 0; i < digits.length; i++) {
            s+=digits[i];
        }
        int num=Integer.parseInt(s)+1;
        String s1=Integer.toString(num);
        int [] arr=new int[s1.length()];
        for (int i = 0; i < s1.length(); i++) {
            arr[i]=Character.getNumericValue(s1.charAt(i));
        }
        return arr;
    }

    public static void main(String[] args) {
        System.out.println( plusOne(new int[]{1,2,3}));
    }
}
