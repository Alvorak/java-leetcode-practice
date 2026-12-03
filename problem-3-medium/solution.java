import java.util.HashSet;
import java.util.Set;
// Sliding window
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxCadena = 0;
        Set<Character> secuencia = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            // Get the current character
            char c = s.charAt(right);
            // While the character exists in the HashSet:
            while (secuencia.contains(c)) {
                // Remove the character at left
                secuencia.remove(s.charAt(left));
                // Increment left
                left++;
            }
            // Add the current character to the HashSet
            secuencia.add(c);
            // Update the length of the longest substring
            maxCadena = Math.max(maxCadena, right - left + 1);
        }
        return maxCadena;
    }
}