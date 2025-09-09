package string;

public class ReverseTheWrods {
    public  static String reverseWords(String s) {
        String []arr=s.split(" ");
        String reverse="";
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]!=" " && arr[i]!=""){
                if(i==0){
                    reverse+=arr[i];
                }
                else{
                    reverse+=arr[i]+" ";
                }

            }
        }
        return reverse;
    }

    public static void main(String[] args) {
        System.out.println(reverseWords("  hello world  "));
    }
}
