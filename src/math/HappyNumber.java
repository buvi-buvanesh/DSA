package math;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {
   static Set<Integer> seenNumbers = new HashSet<>();
    public static boolean isHappy(int n) {
        int sum=0;
        while (n!=0){
            int a=n%10;
            sum+=a*a;
            n=n/10;
        }
        if (seenNumbers.contains(sum))
            return false;
        seenNumbers.add(sum);
       return sum==1? true:isHappy(sum);
    }

    public static void main(String[] args) {
        System.out.println( isHappy(2));
    }
}
