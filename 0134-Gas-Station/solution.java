/*class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int totalCost = 0;
        int currGas = 0;
        int startIndex = 0;
        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
            currGas += gas[i] - cost[i];
            if (currGas < 0) {
                currGas = 0;
                startIndex = i + 1;
            }
        }
        if (totalGas < totalCost) {
            return -1;
        }
        return startIndex;
    }
}
*/
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       int n =gas.length;
       int total_gas=0;
       int total_cost=0;

        for(int i=0; i<n;i++){
            total_gas+=gas[i];
            total_cost+=cost[i];
        }
        if(total_gas<total_cost){
            return -1;
        }
        int startinx=0;
        int currgas=0;
        for(int i=0; i<n;i++){
            currgas += gas[i] - cost[i];
            if(currgas < 0){
                startinx=i+1;
                currgas=0;
            }
        }
        return startinx;
    }
}
