package string;

public class SubSequence {

    public static boolean isSubsequence(String s, String t) {
        if(s.equals(""))return true;
        String sch[]=s.split("");
        int count=0;
       for (int i=0;i<sch.length;i++) {
         if(t.contains(sch[i])){
         t=t.substring(t.indexOf(sch[i])+1,t.length());
             count++;
         }

       }
       if(count==s.length()){
           return true;
       }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(  isSubsequence("","ahbgdc"));
    }
}
