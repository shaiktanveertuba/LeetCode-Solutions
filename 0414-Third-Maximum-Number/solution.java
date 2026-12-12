class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int discnt=1;
        int max=nums[nums.length-1];
        for(int i=nums.length-2 ;i>=0;i--){
            if(nums[i]!=nums[i+1]){
                discnt++;
            }
            if(discnt==3){
                return nums[i];
            }
        }
        return max;
    }
}