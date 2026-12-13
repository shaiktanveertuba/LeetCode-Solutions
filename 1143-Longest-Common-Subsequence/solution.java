class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int nr=text1.length()+1;
        int nc=text2.length()+1;
         int[][] dp=new int[nr][nc];

         //rest
         for(int i=1; i<nr;i++){ //start from 1 not zero because we have to compare left and top cells
            for(int j=1;j<nc;j++){
                if(text1.charAt(i-1)==text2.charAt(j-1))
                {
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else{
                    int left=dp[i][j-1];
                    int top=dp[i-1][j];
                    dp[i][j]=Math.max(left,top);
                }
            }
         }
         return dp[nr-1][nc-1];
    }
}