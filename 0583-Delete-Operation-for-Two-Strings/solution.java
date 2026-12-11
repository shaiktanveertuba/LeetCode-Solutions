class Solution 
{
    public int minDistance(String word1, String word2) 
    {
        int nr=word1.length()+1;
        int nc=word2.length()+1;
        int[][] dp=new int[nr][nc];

        //row 0
            for(int j=1; j<nc;j++){
                dp[0][j]=j;
            }
        //col 0
            for(int i=1;i<nr;i++){
                dp[i][0]=i;
            }
        //rest position
        for(int i=1;i<nr;i++){
            for(int j=1;j<nc;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1))
                {
                    // diagonal of dp[i][j] = dp[i-1][j-1].
                    dp[i][j]=dp[i-1][j-1];
                }
                else //when characters of word1 and word 2 are not equal
                {
                    int left= dp[i][j-1];
                    int top= dp[i-1][j];
                    dp[i][j]=Math.min(left,top) + 1; // only works for 2 arguments not for 3

                }
            
            }   
        }
        return dp[nr-1][nc-1];
    }    
}