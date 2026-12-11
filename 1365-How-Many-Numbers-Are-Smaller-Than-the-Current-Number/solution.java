class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] arr = new int[101];
        for(int num:nums){
            arr[num] +=1;
        }
        for(int i=1;i<arr.length; i++){
            arr[i] += arr[i-1];
        }
        int[] res = new int[nums.length];
        for(int i =0; i<nums.length; i++){
            if(nums[i]==0){
                res[i]=0;
            }
            else{
                res[i]=arr[nums[i]-1];
            }
        }
        return res;
    }
}