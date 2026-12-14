class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=heights.length;
        for(int i=0;i<n;i++){
            int mxindex=i;
            for(int j=i+1;j<n;j++){
                if(heights[j]>heights[mxindex]){
                    mxindex=j;
                }
            }
            int tempheight=heights[i];
            heights[i]=heights[mxindex];
            heights[mxindex]=tempheight;
            String tempName=names[i];
            names[i]=names[mxindex];
            names[mxindex]=tempName;
        }
        return names;
    }
}