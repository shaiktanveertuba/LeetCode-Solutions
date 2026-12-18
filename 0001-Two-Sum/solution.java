class Solution {
    public int[] twoSum(int[] nums, int target) {
        //hash map
        // array is not in sorted order
        /*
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
        */
           for (int i = 1; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {

                if (nums[j] + nums[j-i] == target) {
                    return new int[]{j, j-i};
                }
            }
        }

        return null;
    }
}