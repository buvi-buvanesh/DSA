package array;

import java.util.ArrayList;
import java.util.List;

public class ExtraCandies {
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> status=new ArrayList();
        int max=candies[0];
        for(int i=1;i<candies.length;i++){
            if(candies[i]>max) max=candies[i];
        }
        for(int i=0;i<candies.length;i++){
            if(candies[i]+extraCandies>max)
                status.add(true);
            else
                status.add(false);
        }
        return status;
    }

    public static void main(String[] args) {
        kidsWithCandies(new int[]{2,3,5,1,3},3);
    }
}
