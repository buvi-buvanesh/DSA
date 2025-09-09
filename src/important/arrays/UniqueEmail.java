package important.arrays;

import java.util.HashSet;
import java.util.Set;

public class UniqueEmail {

    public static void main(String[] args) {
        System.out.println(numUniqueEmails(new String[]{"test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"}));
    }
    public static int numUniqueEmails(String[] emails) {
        Set<String> unique=new HashSet<>();
        for(String s:emails){
            String []second=s.split("@");
            second[0]=validateFirstHalf(second[0]);
            second[1]="@".concat(second[1]);
            unique.add(second[0].concat(second[1]));
        }
        return unique.size();
    }
    public static String validateFirstHalf(String first){
        if(first.contains(".")){
           first= first.replace(".","");
        }
        if (first.contains("+")){
            first=first.substring(0,first.indexOf("+"));
        }
        return first;
    }

}
