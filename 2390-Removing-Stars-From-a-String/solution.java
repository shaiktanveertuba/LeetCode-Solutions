class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(c!='*'){
                st.push(c);
            }
            else if(!st.isEmpty()){//stack is empty are not mandatory
                st.pop();
            }
        }
        StringBuilder res=new StringBuilder();
        for(char ch:st){ // feching in a fashion like bottom to up
                res.append(ch);
        }
        return res.toString(); // res is stringbuilder but we need string as output.
    }
}