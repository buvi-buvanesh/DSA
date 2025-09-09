package important.string;

import java.util.Stack;

public class RemoveOuterParenthesis {

    public static void main(String[] args) {

        removeOuterParentheses("(()())(())");
    }

    public static String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int openCount = 0; // Tracks the balance of parentheses

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (openCount > 0) { // Add to result if it's not the outermost '('
                    result.append(c);
                }
                openCount++;
            } else if (c == ')') {
                openCount--;
                if (openCount > 0) { // Add to result if it's not the outermost ')'
                    result.append(c);
                }
            }
        }

        return result.toString();
    }
}
