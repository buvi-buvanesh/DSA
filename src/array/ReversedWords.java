package array;

public class ReversedWords {
        public static String reverseWords(String s) {
            String [] p=s.trim().replace("\\s+","").split(" ");
            String sNew="";
            for(int i=p.length-1;i>=0;i--){
                if(p[i].equals("")) continue;
                sNew+=p[i];
                sNew+=" ";
            }
            return sNew.trim();
        }

    public static void main(String[] args) {
          String s=   reverseWords("a good   example ");
        System.out.println(s);
    }
}
