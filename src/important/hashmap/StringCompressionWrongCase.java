package important.hashmap;

import java.nio.CharBuffer;
import java.util.*;
import java.util.stream.Collectors;

public class StringCompressionWrongCase {

    public  static int compress(char[] chars) {
        List <String>str=new ArrayList<>();
        int length=0;
       Map<Character,Integer> map=CharBuffer.wrap(chars)
                .chars().mapToObj(i -> (char) i).collect(Collectors.toMap(
                        i->i,
                        j->1,
                Integer::sum
                ));
       length+=map.size();
        System.out.println(map);
            int x=0;
            for(Map.Entry<Character,Integer> maps: map.entrySet()){
                chars[x++]=maps.getKey();
                if (maps.getValue()==1){

                }
                else {
                    String len=String.valueOf(maps.getValue());
                length+=len.length();
                for (int i=0;i<len.length();i++){
                    chars[x++]=len.charAt(i);
                }
                }
            }
            for (int j=length;j<chars.length;j++){
                chars[j]='\0';
            }
         return length;
    }

    public static void main(String[] args) {
   int length= compress(new char[]{'a','b','b','b','b','b','b','b','b','b','b','b','b'});
        System.out.println(length);
    }


}
