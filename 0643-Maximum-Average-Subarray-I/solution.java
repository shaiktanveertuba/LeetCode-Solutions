class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int lp=0;
        long currsum=0;
        long maxsum=0;
        for(int i=0 ; i<k;i++){ //maxsum for fixed k 
            currsum +=nums[i];
        }
        maxsum=currsum;
        for(int rp=k;rp<nums.length;rp++){ // maxsum for remaining 
            currsum-=nums[lp]; // after removing the lp then only increase lp.
            lp++;
            currsum+=nums[rp];
            maxsum=Math.max(maxsum,currsum);
        }
        return (double) maxsum/k;
    }
}