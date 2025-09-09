package important.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class UniqueOccurence {
    public static boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }

        }

        Set<Integer> s = map.entrySet()
                .stream()
                .map(Map.Entry::getValue)
                .collect(Collectors.toSet());

        if(s.size()==map.size())
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        boolean b=uniqueOccurrences(new int []{1,2,2,1,1,3});
    }
}
