class Solution {
    public int heightChecker(int[] heights) {
        /*
        1.create copy of original array
        2.sort the coiprd array
        3.initialize count=0
        4.for(int i=0;i<heights.length;i++){
            i.if ele are different
            ii.increment count
            }
        5.return count
         */
         int[] expected=heights.clone();
         Arrays.sort(expected);
         int count=0;
         for(int i=0;i<heights.length;i++){
            if(heights[i]!=expected[i]){
                count++;
            }
         }
         return count;
    }
}