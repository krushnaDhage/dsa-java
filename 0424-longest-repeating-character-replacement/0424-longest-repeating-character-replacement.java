class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxFreq = 0;
        int max = 0;
        int j = 0;

        for(int i = 0; i < s.length(); i++) {

            // Expand window
            char ch = s.charAt(i);
            freq[ch - 'A']++;

            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // Shrink invalid window
            while((i - j + 1) - maxFreq > k) {
                freq[s.charAt(j) - 'A']--;
                j++;
            }

            // Update maximum length
            max = Math.max(max, i - j + 1);
        }

        return max;
    }
}