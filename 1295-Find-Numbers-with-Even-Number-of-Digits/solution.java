class Solution {
    public int findNumbers(int[] nums) {
          int count=0;
        for(int x:nums){
            if(countDigits(x) % 2 ==0){
                count++;
            }
        }
        return count;
    }
    public int countDigits(int x) {
        int cnt = 0;
        while (x > 0) {
            x /= 10;
            cnt++;
        }
        return cnt;
    }
}
