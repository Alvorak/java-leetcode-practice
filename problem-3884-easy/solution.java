class Solution {
    public int firstMatchingIndex(String s) {
        int sizeString = s.length(); //store size
        // Look through the string and check if the characters match
        for (int i = 0; i < (sizeString + 1) / 2; i++){ //loop through half of the string
            if(s.charAt(i) == s.charAt(sizeString - i - 1)){ //check if the characters match
                return i;
            }
        }
        return -1; //no matching index found
    }
}