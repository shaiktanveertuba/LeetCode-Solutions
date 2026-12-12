class Solution
 {
    public boolean validateStackSequences(int[] pushed, int[] popped) 
    {
        Stack<Integer> stack = new Stack<>();
        int j = 0;
        int n=pushed.length;
        int m=pushed.length;
        if (pushed == null || popped == null || n != m) 
        {
            return false;
        }
        for(int i=0;i<n;i++)
        {
            stack.push(pushed[i]);
            while (!stack.isEmpty() && stack.peek() == popped[j]) 
            {
                stack.pop();
                j++; // doing peek and pop we have check is stack empty or not mandatory
            }
        }
        return stack.isEmpty();

    }
}

