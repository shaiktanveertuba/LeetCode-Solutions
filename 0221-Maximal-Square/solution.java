class Solution {
    public int maximalSquare(char[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int nr=matrix.length;
        int nc=matrix[0].length;
        int[][] dp = new int[nr][nc];
        int max= 0;
        
        // row 0
        for(int j=0;j<nc;j++){
            if(matrix[0][j]=='1'){
                dp[0][j]=1;
                max=1;
            }
        }
        // col 0
        for(int i=0;i<nr;i++){
            if(matrix[i][0]=='1'){
                dp[i][0]=1;
                max=1;
            }
        }

        // rest position
        for(int i=1;i<nr;i++){
             for(int j=1;j<nc;j++){
                if(matrix[i][j]=='1'){
                    int top=dp[i-1][j];
                    int dia=dp[i-1][j-1];
                    int left=dp[i][j-1];
                    dp[i][j]=Math.min(Math.min(left,dia),top)+1;
                    max=Math.max(max,dp[i][j]);
                }
          }
        }
        return max * max;
    }
}