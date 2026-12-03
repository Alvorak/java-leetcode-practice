class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 1; // Initialize k
        for (int i = 1; i < nums.length; i ++){ // Start at i = 1 because the first element is always unique
            if (nums[i] != nums[i - 1]) { // If the current element differs from the previous one, copy it to position k and increment k
                nums[k] = nums[i]; 
                k ++;
            } // If the current element equals the previous one, ignore it and continue
        }
        return k; // Return k, the number of unique elements in the array
    }
}