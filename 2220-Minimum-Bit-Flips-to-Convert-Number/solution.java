class Solution {
    public int minBitFlips(int start, int goal) {
        int res=start ^ goal;
        int count=0;
        while(res!=0)
        /*
        while(res!=0){
            res=res&(res-1);
            count++;
        }
        return count;
        
        
         */
        {
            if((res & 1) !=0){ //or  if((res & 1) =1)
                count++;
            }
            res = res>>>1;
        }
        return count;
    }
}