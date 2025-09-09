package string;

public class Reverse {
    public static boolean isPalindrome(String s) {
        String result = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        StringBuilder n=new StringBuilder(result).reverse();
        StringBuilder builder = new StringBuilder(result);
        return n.compareTo(builder) == 0 ? true : false;
//        return n.equals(new StringBuilder(result))?true:false;
    }

    public static void main(String[] args) {
        System.out.println( isPalindrome("A man, a plan, a canal: Panama"));
    }
}
