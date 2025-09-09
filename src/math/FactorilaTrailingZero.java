package math;

public class FactorilaTrailingZero {
    public static int trailingZeroes(int n) {
        Integer m=n;
        Integer mul=1;
        int count=0;
        while(m>0){
            mul*=m;
            m--;
        }
        while(mul>0){
            if(mul%10==0){
                count++;
            }
            else{
                return count;
            }
            mul/=10;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(trailingZeroes(30));
    }
}
