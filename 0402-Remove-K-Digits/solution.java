class Solution
{
    public String removeKdigits(String num, int k) 
    {
        Stack<Character> st=new Stack<>();
        for(char c:num.toCharArray())
        {
            while(!st.isEmpty() && (k>0) &&st.peek() > c)
            { // checking char there or not
                st.pop();
                k--;
            }
            st.push(c);
        }
        while(!st.isEmpty() && (k>0)) // placing str char and traversenand then also we have k>0
        {
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        for(char ch:st){ // fetching in a fashion like bottom to top
                sb.append(ch);
        }
        if(sb.toString()==""){ // if string is empty append 0 to empty string
            return "0";
        }
        
       int i = 0;
       while (i < sb.length() && sb.charAt(i) == '0') {
         sb.deleteCharAt(i);
        }
    
        return sb.toString();
    }
}