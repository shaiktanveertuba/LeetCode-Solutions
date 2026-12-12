class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        int mn=Integer.MAX_VALUE;
        int currsum=0;
        for(int right=0;right<nums.length;right++){
            currsum+=nums[right];
            while(currsum>=target){
                // reducing the window
                int currlen=right-left+1;
                mn = Math.min(mn,currlen);
                currsum -= nums[left];
                left++;
            }
            
        }
        if(mn==Integer.MAX_VALUE){
            return 0;
        }
        return mn;
    }
}