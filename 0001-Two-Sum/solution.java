class Solution {
    public int[] twoSum(int[] nums, int target) {
        //hash map
        // array is not in sorted order
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int req = target - nums[i];
            if (map.containsKey(req)) {
                return new int[] { map.get(req), i };
            } else {
                map.put(nums[i], i);//(nums[2],i) these can interchanged
            }
        }
        return new int[] { -1, -1 };
    }
}