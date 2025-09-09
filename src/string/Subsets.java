package string;

import java.util.ArrayList;
import java.util.List;

public class Subsets {

    public static List<String> wordSubsets(String[] words1, String[] words2) {
        List<String>output=new ArrayList<String>();
        String s="";
        for (String n:words2){
            s+=n;
        }
        char []ch=s.toCharArray();
        for(int i=0;i<words1.length;i++){
            int count=0;
            String prev=words1[i];
            for(int j=0;j<ch.length;j++){
                if(words1[i].contains(String.valueOf(ch[j]))){
                    words1[i]=words1[i].replaceFirst(String.valueOf(ch[j]),"");
                    count++;
                }
            }
            if(count==ch.length)
                output.add(prev);
        }
        return output;
    }

    public static void main(String[] args) {
        List<String> output=wordSubsets(new String[]{"amazon","apple","facebook","google","leetcode"},new String[]{"e","oo"});
        System.out.println(output);
    }
}
