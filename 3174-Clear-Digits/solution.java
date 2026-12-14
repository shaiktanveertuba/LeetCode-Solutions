class Solution {
    public String clearDigits(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!Character.isDigit(ch)){
                st.push(ch);
            }
            else if(!st.isEmpty()){
                st.pop();
            }
        }
        String res="";
        for(char ch:st){
            res+=ch;
        }
        return res;
    }
}