package important.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LargeGroupPositions {

    public static void main(String[] args) {
        System.out.println(largeGroupPositions("abcdddeeeeaabbbcd"));
    }
    public static List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> result = new ArrayList<>();
        int i=0,j=s.length(),count=0;
        while(i<j){
            count=1;
            int x=i+1;
            while(i<x&&x<j){
                if(s.charAt(i)==s.charAt(x)){
                    count++;
                    x++;
                }
                else
                    break;
            }
            if(count>=3)
                result.add(new ArrayList<>(Arrays.asList(i, x-1)));

            i=x;

        }
        return result;
    }
}
