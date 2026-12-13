class Solution {
    public int countLargestGroup(int n) {
        
        Map<Integer,Integer> map=new HashMap<>();
         int digitsum=0;
        // every value of i we are doing digit sum
        for(int i=1;i<=n;i++){
           // int digitsum=finddigitsum(i); // user defined function.
            if(i < 10){
                digitsum=i;
            }
            else{
                digitsum=finddigitsum(i);
            }
            map.put(digitsum,map.getOrDefault(digitsum,0)+1);
        }
        //2nd loop is for finding out what is maximum element hashmap in value  
        int mx=0;
        for(int occurance:map.values()){ // .values used to fetch values from hashmap
            mx=Math.max(mx,occurance);
        }
        // so how many keys are possessing same value
        int cnt=0; 
        for(int occurance:map.values()){
            if(occurance==mx){
                cnt++;
            }
        }
        return cnt;
    }
    public int finddigitsum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }  
}
