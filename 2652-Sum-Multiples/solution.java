class Solution {
    public int sumOfMultiples(int n) {
        int sum=0;
        for(int i=1;i<=n;i++){ // 0 not include
            if(i%3==0 || i%5==0 || i%7==0){
                sum+=i; // adding the i
            }
        }
        return sum;
    }
}