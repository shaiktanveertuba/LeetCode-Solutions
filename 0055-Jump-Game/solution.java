class Solution
{
    public boolean canJump(int[] nums) 
    {
        // s1 =fing length nums
        int n = nums.length;
        //s2 = Assign last position = n-1
        int lp=n-1;
        // s3= iterate from  n-2 to 0
        for(int i = n-2 ; i>= 0; i--)
        {
            //if cp(i)+steps>=last position ==> update lp
            if(i + nums[i] >= lp)
            {
                lp=i;
            }
        }
        // after looping : if last pos==0.
        return lp==0;
    }
}