class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0; // Tracks the position for valid elements
        
        for (int i = 0; i < nums.length; i++) {
            // Keep the element if it does not match val
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        
        return k;
    }
}