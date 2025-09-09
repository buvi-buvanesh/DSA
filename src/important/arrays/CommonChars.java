package important.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommonChars {

    public static List<String> commonChars(String[] words) {
        Map<Character, Integer> map = new HashMap<>();
        String initialValue = words[0];

        // Initialize frequency map with the first word
        for (int i = 0; i < initialValue.length(); i++) {
            char currentChar = initialValue.charAt(i);
            map.put(currentChar, map.getOrDefault(currentChar, 0) + 1);
        }

        // Update the map based on subsequent words
        for (int i = 1; i < words.length; i++) {
            String word = words[i];
            Map<Character, Integer> tempMap = new HashMap<>();

            for (int j = 0; j < word.length(); j++) {
                char currentChar = word.charAt(j);
                tempMap.put(currentChar, tempMap.getOrDefault(currentChar, 0) + 1);
            }

            // Retain only the minimum frequency of common characters
            for (char key : map.keySet()) {
                if (tempMap.containsKey(key)) {
                    map.put(key, Math.min(map.get(key), tempMap.get(key)));
                } else {
                    map.put(key, 0);
                }
            }
        }

        // Prepare the result list based on the final map
        List<String> result = new ArrayList<>();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int count = entry.getValue();
            for (int i = 0; i < count; i++) {
                result.add(String.valueOf(entry.getKey()));
            }
        }

        return result;
    }


    public static void main(String[] args) {
        commonChars(new String[]{"bella","label","roller"});
    }
}
