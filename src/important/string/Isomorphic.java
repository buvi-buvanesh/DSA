package important.string;

import java.util.HashMap;
import java.util.Map;

public class Isomorphic {

    public static boolean isIsomorphic(String s, String t) {
        Map<Character,Character> map=new HashMap<Character,Character>();
        int i=0;
        while(i<s.length()){
            if(map.containsKey(s.charAt(i))){
                if(!map.get(s.charAt(i)).equals(t.charAt(i))){
                    return false;
                }
            }
            else{
                map.put(s.charAt(i),t.charAt(i));
            }
            i++;
        }
        return true;

    }

    public static void main(String[] args) {
        boolean s=isIsomorphic("badc","baba");
    }
}
