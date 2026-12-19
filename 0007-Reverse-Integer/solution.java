class Solution {
    public int reverse(int x) {
        int rev=0;
        while(x!=0)
        {
            // Add overflow checks here if solving.
        
            if (rev > Integer.MAX_VALUE / 10){
                return 0; 
            }

            if(rev < Integer.MIN_VALUE / 10){
                return 0;
            }
            int digit=x%10; //remainder
            rev=rev*10+digit; //reversed numbers 
            x=x/10;//quotient
        }
        return rev;
    }
    
}