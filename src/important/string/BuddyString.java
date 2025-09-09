package important.string;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BuddyString {

    public static void main(String[] args) {
        System.out.println(buddyStrings("ab","ab"));
    }

    public static boolean buddyStrings(String s, String goal) {
        // Check if the lengths are different
        if (s.length() != goal.length()) {
            return false;
        }

        // If strings are identical, check for duplicate characters
        if (s.equals(goal)) {
            Set<Character> charSet = new HashSet<>();
            for (char c : s.toCharArray()) {
                if (!charSet.add(c)) {
                    return true; // Found duplicate, swap is possible
                }
            }
            return false; // No duplicates, swap is not possible
        }

        // Find indices where characters differ
        List<Integer> invalidIndex = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != goal.charAt(i)) {
                invalidIndex.add(i);
            }
        }

        // If there are more than 2 mismatches, swapping is not possible
        if (invalidIndex.size() != 2) {
            return false;
        }

        // Check if swapping the mismatched characters makes the strings equal
        int i = invalidIndex.get(0);
        int j = invalidIndex.get(1);
        return s.charAt(i) == goal.charAt(j) && s.charAt(j) == goal.charAt(i);
    }}

