package array;

public class LongestCommonPre {
    public static String longestCommonPrefix(String[] strs) {
        String m="";
        for(int i=0;i<strs[0].length();i++){
            int count=0;
            int c=strs.length-1;
            for(int j=1;j<strs.length;j++){
                if(strs[j].length()<=i){
                    return m;
                }
                if(strs[0].charAt(i)==(strs[j].charAt(i))){
                    count++;
                }
            }
            if(count==c){
                m+=strs[0].charAt(i);
            }
            else{
                return m;
            }
        }
        return m;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"ab","a"}));
    }
}
