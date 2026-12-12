class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        Stack<Integer> stack=new Stack<>();
        int res[] = new int[n];

        //indexing from n-1
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && (temperatures[i]>=temperatures[stack.peek()])){
                stack.pop();
            }
            // stack isempty and tos<ct
            if(!stack.isEmpty()){
                res[i]=stack.peek()-i;
            }
            stack.push(i);
        }
        return res;
    }
}