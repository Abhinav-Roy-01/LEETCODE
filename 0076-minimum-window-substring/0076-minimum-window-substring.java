import java.util.*;

class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) return "";

        Map<Character, Integer> map = new HashMap<>();

        // Step 1: Store frequency of characters in t
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int required = map.size();
        int formed = 0;

        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        Map<Character, Integer> window = new HashMap<>();

        // Step 2: Expand the window
        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

            if (map.containsKey(c)) {

                window.put(c, window.getOrDefault(c, 0) + 1);

                if (window.get(c).equals(map.get(c))) {
                    formed++;
                }
            }

            // Step 3: Shrink the window while valid
            while (formed == required) {

                int windowLength = right - left + 1;

                // Update minimum window
                if (windowLength < minLength) {
                    minLength = windowLength;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);

                if (map.containsKey(leftChar)) {

                    window.put(leftChar, window.get(leftChar) - 1);

                    if (window.get(leftChar) < map.get(leftChar)) {
                        formed--;
                    }
                }

                left++;
            }
        }

        // Step 4: Return result
        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(startIndex, startIndex + minLength);
    }
}