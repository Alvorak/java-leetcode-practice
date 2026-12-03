class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0; // Initialize k
        for (int i = 0; i < nums.length; i ++){ // Start at i = 0 because we need to check every array element
            if (nums[i] != val) { // If the current element differs from the value to remove, copy it to position k and increment k
                nums[k] = nums[i]; 
                k ++;
            } // If the current element equals the value to remove, ignore it and continue
        }
        return k; // Return k, the number of elements remaining in the array
    }
}