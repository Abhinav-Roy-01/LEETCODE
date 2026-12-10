class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];

        int left = 0;
        int best = 0;
        int maxFreq = 0;

        for (int right = 0; right < s.length(); right++) {

            int index = s.charAt(right) - 'A';

            // Add current character
            freq[index]++;

            // Update maximum frequency
            maxFreq = Math.max(maxFreq, freq[index]);

            // Shrink window if replacements exceed k
            while ((right - left + 1) - maxFreq > k) {
                int leftIndex = s.charAt(left) - 'A';
                freq[leftIndex]--;
                left++;
            }

            // Update maximum window length
            best = Math.max(best, right - left + 1);
        }

        return best;
    }
}