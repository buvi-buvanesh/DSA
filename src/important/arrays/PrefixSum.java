package important.arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class PrefixSum {

    public static int largestAltitude(int[] gain) {
        int sum=0;
        TreeSet<Integer> altitudePoint=new TreeSet<>();
        altitudePoint.add(0);
        for (int i = 0; i < gain.length; i++) {
            sum+=gain[i];
            altitudePoint.add(sum);
        }

        return altitudePoint.last();
    }

    public static void main(String[] args) {
     int max=largestAltitude(new int[]{-4,-3,-2,-1,4,3,2});
        System.out.println(max);
    }
}
