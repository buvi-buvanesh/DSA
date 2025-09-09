package important.string;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RemoveStart {

    public static String removeStars(String s) {
//        Stack stack=new Stack();
//        int i=0;
//        while(i<s.length()){
//            if(s.charAt(i)=='*')
//                stack.pop();
//            else
//                stack.push(s.charAt(i));
//        i++;
//        }
//        List<String> buvi =  stack.stream().map(Object::toString).toList();
//        return buvi.stream().reduce("", (acc, k) -> acc + k);

        //alternate way

        StringBuilder sb = new StringBuilder();
        int i=0,j=i+1;
        while (i<s.length()) {
            if(s.charAt(j)=='*'||s.charAt(i)=='*'){
                i=i+2;
                j=j+2;
            }
            else{
                sb.append(s.charAt(i));
                i++;
                j++;
            }
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        String replaced=removeStars("leet**cod*e");
        System.out.println(replaced);
    }
}
