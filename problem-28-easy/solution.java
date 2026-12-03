class Solution {
    public int strStr(String haystack, String needle) {
        for (int i = 0; i <= haystack.length() - needle.length(); i++) { // Loop through the haystack string
            if (haystack.charAt(i) == needle.charAt(0)) { // Check if the first character matches
                boolean match = true;
                for (int j = 0; j < needle.length(); j++) { // Loop through the needle string
                    if (haystack.charAt(i + j) != needle.charAt(j)) { // Check if the characters match
                        match = false;
                        break; // If any character doesn't match, break the loop
                    }
                }
                if (match) { 
                    return i; // If all characters match, return the starting index 
                }
            }
        }
        return -1;
    }
}