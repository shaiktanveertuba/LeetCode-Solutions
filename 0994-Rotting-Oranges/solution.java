import java.util.LinkedList;
class Solution {
    public int orangesRotting(int[][] grid) {
        int nr=grid.length;
        int nc=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        int fo=0;
        for(int i=0;i<=nr-1;i++){
            for(int j=0;j<=nc-1;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    fo++;// we can also write in else 
                }
            }
        }
        if(fo==0){
            return 0;
        }
        int min=0;
       // int[][] dir={{0,1},{0,-1},{1,0},{-1,0}}; // right,left,down,up
      // int[][] dir={{0,1},{0,-1},{-1,0},{1,0}};// right,left,up,down
       int[][] dir={{0,-1},{0,1},{1,0},{-1,0}};// left.right.up,down
        while(!q.isEmpty() && fo>0){
            int size=q.size();
            min++;
            for(int i=0;i<=size-1;i++){
                int[] ele=q.poll();
                int x=ele[0];
                int y=ele[1];// both gives the location of rotten oragne
                for(int[] cor:dir){
                    int row=x+cor[0];
                    int col=y+cor[1];
                    if(row>=0 && row<nr && col>=0 && col<nc && grid[row][col]==1 ){
                        // valid grid position, it contains fresh orange
                        // if condition is most important
                        // no order forbelow statements
                        q.offer(new int[]{row,col});
                        fo--;
                        grid[row][col]=2; 
                    }
                }
            }
        }
        // return (fo==0)?min:-1;
        if(fo==0){
            return min;
        }
        return -1;
    }
}