package important.arrays;

import java.util.ArrayList;
import java.util.List;

public class AddTwoArrayFrom {

        public static List<Integer> addToArrayForm(int[] num, int k) {
            List<Integer> result = new ArrayList<>();
            int carry = k;
            int i = num.length - 1;

            // Process digits from the end of the array and add k
            while (i >= 0 || carry > 0) {
                if (i >= 0) {
                    carry += num[i];
                    i--;
                }
                result.add(0, carry % 10); // Add the least significant digit to the front
                carry /= 10;              // Update the carry
            }

            return result;
        }

    public static void main(String[] args) {
        addToArrayForm(new int[]{1,2,0,0},32);
    }
}
