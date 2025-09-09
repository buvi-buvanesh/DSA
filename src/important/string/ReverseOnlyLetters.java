package important.string;

public class ReverseOnlyLetters {

    public static void main(String[] args) {
        System.out.println(reverseOnlyLetters("ab-cd"));
    }

    public static String reverseOnlyLetters(String s) {
        char[] ch = s.toCharArray();
        int i = 0, j = ch.length - 1;

        while (i < j) {
            // Check if the character at i is a letter
            if (Character.isLetter(ch[i])) {
                // Check if the character at j is a letter
                if (Character.isLetter(ch[j])) {
                    // Swap the letters
                    char temp = ch[i];
                    ch[i] = ch[j];
                    ch[j] = temp;
                    i++;
                    j--;
                } else {
                    // Move j to the left if not a letter
                    j--;
                }
            } else {
                // Move i to the right if not a letter
                i++;
            }
        }
        return new String(ch);
    }
}
