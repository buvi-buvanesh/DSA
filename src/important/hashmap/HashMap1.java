package important.hashmap;

import java.util.HashMap;
import java.util.Map;

public class HashMap1 {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map=new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            int required=0;
            required=target-nums[i];
            if(map.containsKey(required))
                return new int[]{map.get(required),i};
            else
                map.put(nums[i],i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
     twoSum(new int[]{2,7,11,15},9);
    }
}
