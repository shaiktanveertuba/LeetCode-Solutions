import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        
        // Looping through each character directly
        for (char c : s.toCharArray()) {  //using for each
            // If it is an opening bracket, push the current opening  bracket into stack
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } 
            // If it is a closing bracket, verifying  it matches with the top of the stack or not 
            else {
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }
        
        // If the stack is empty, all brackets were perfectly matched and result is true.
        return stack.isEmpty();
    }
}
