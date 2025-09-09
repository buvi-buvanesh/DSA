package math;

class NumberPalindrome {
    public static boolean isPalindrome(int x) {
        String pl=Integer.toString(x);
        String [] spl=pl.split("");
        String sp="";
        for(int i=spl.length-1;i>=0;i--){
            sp+=spl[i];
        }
        return pl.equals(sp)?true:false;

    }

    public static void main(String[] args) {
        System.out.println( isPalindrome(121));
    }
}