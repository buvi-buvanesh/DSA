package important;

public class ReverseNumber {

    public static int reverse(int x) {
//        if (!(x >= -Math.pow(2, 31) && x <= Math.pow(2, 31)-1) || x == -1){
//            return 0;
//        }
        long y=x;
        long reverse=0;
        while(y!=0){
            reverse=reverse*10+y%10;
            y=y/10;
        }

        if(reverse > Integer.MAX_VALUE || reverse < Integer.MIN_VALUE) return 0;
        return(int) reverse;
    }

    public static void main(String[] args) {
        int n=reverse(1534236469);
    }
}
