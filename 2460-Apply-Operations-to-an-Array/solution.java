class Solution {
    public int[] applyOperations(int[] nums) {
        int n =nums.length; // nums length  
                 // i =0 to n-2  //

        for(int i=0; i<=n-2 ;i++){ // i=0 to i<=n-1
            if(nums[i] == nums[i+1]){
                nums[i] =nums[i] * 2;
                nums[i+1]=0;
            }
        }
        int[] res = new int[n];
        int k=0;
        for(int i=0; i<=n-1;i++){
            if(nums[i]!=0){
                res[k]=nums[i];
                k++;
            }
        }
        return res;
    }
}