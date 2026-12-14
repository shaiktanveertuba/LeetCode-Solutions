class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        Map<Integer, Integer> map = new TreeMap<>();
        for(int[] ele : nums1){
            map.put(ele[0],ele[1]);
        }
        for(int[] ele:nums2){
            map.put(ele[0], map.getOrDefault(ele[0],0)+ele[1]);
        }
        // fetchs the key and value --> entryset
        int[][] res=new int[map.size()][2];
        int i=0;
        /*
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            res[i][0]=entry.getKey();
            res[i][1]=entry.getValue();
            i++;
        }
        */
        for(int k : map.keySet()){
        res[i][0]=k;
        res[i][1]=map.get(k);
        i++;
        }
        return res;
    }
}