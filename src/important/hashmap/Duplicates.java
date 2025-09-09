package important.hashmap;

import java.util.HashMap;
import java.util.Map;

public class Duplicates {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            int position=0;
            if(map.containsKey(nums[i])){
                position=Math.abs(map.get(nums[i])-i);
                if(position<=k)
                    return true;
            }
            else{
                map.put(nums[i],i);
            }

        }
        return false;
    }

    public static void main(String[] args) {
        boolean b=containsNearbyDuplicate(new int[]{1,0,1,1},1);
    }
}
