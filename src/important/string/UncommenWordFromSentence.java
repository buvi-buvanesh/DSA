package important.string;

import java.util.*;

public class UncommenWordFromSentence {

    public static void main(String[] args) {
        System.out.println(uncommonFromSentences("apple apple","banana"));
    }
    public static String[] uncommonFromSentences(String s1, String s2) {
        String[] s1Array = s1.split(" ");
        String[] s2Array = s2.split(" ");

        // Use maps to track frequency of words in both sentences
        Map<String, Integer> freqMap1 = new HashMap<>();
        Map<String, Integer> freqMap2 = new HashMap<>();

        // Fill frequency maps for each sentence
        for (String word : s1Array) {
            freqMap1.put(word, freqMap1.getOrDefault(word, 0) + 1);
        }
        for (String word : s2Array) {
            freqMap2.put(word, freqMap2.getOrDefault(word, 0) + 1);
        }

        // List to hold the uncommon words
        List<String> resultList = new ArrayList<>();

        // Add words from the first sentence that appear only once and not in the second sentence
        for (String word : freqMap1.keySet()) {
            if (freqMap1.get(word) == 1 && !freqMap2.containsKey(word)) {
                resultList.add(word);
            }
        }

        // Add words from the second sentence that appear only once and not in the first sentence
        for (String word : freqMap2.keySet()) {
            if (freqMap2.get(word) == 1 && !freqMap1.containsKey(word)) {
                resultList.add(word);
            }
        }

        // Convert the result list to an array
        return resultList.toArray(new String[0]);
    }}
