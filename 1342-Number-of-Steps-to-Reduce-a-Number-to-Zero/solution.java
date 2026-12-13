class Solution {
    public int numberOfSteps(int num) {
        int count=0;
        while(num!=0){
            if((num & 1)==0){  // num>0
                // even
                num=num/2;
                count++;
            }
            else{
                // odd
                num=num-1;
                count++;
            }
            //count++ after while we can count or sepate we can count in if and else
        }
        return count;
    }
}