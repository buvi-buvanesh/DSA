package important.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DiffereneTwoArray {
    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<Integer>a=Arrays.stream(nums1).distinct().boxed().collect(Collectors.toList());
        List<Integer>b=Arrays.stream(nums2).distinct().boxed().collect(Collectors.toList());
        List<List<Integer>>c=new ArrayList<>(new ArrayList<>());
        List<Integer>d=Arrays.stream(nums1).distinct().boxed().collect(Collectors.toList());
        a.removeAll(b);
        b.removeAll(d);
        c.add(a);
        c.add(b);
        return c;
    }
    public static void main(String[] args) {
        System.out.println(findDifference(new int[]{1,2,3},new int[]{2,4,6}));
    }
}
