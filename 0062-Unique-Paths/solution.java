class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp= new int[m][n];
        for(int j=0;j<=n-1;j++){ //row value 1
            dp[0][j]=1;
        }
        for(int i=0; i<=m-1;i++){ //col value 1
            dp[i][0]=1;
        }
        for(int i=1;i<=m-1;i++){
            for(int j=1;j<=n-1;j++)
            {
                dp[i][j] = dp[i][j-1] + dp[i-1][j];
            }
        }
        return dp[m-1][n-1];
    }
}