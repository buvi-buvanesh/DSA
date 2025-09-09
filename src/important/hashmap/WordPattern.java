package important.hashmap;

import java.util.HashMap;
import java.util.Map;

public class WordPattern {
    public static boolean wordPattern(String pattern, String s) {
        Map<Character,String> map=new HashMap<Character,String>();
        String []sp=s.split(" ");
        int i=0;
        while(i<pattern.length()){
            if(map.containsKey(pattern.charAt(i))){
                if(!map.get(pattern.charAt(i)).equals(sp[i]))
                    return false;
            }
            else{
                map.put(pattern.charAt(i),sp[i]);
            }
            i++;
        }
        return true;
    }

    public static void main(String[] args) {
       boolean b=wordPattern("abba","dog dog dog dog");
    }
}
