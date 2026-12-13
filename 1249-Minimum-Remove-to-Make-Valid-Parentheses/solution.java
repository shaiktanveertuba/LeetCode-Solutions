class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Integer> st=new Stack<>();
        int n=s.length();
        boolean[] status=new boolean[n];
        // boolean array

        for(int i=0;i<n;i++)
        {// traversing from beggining to last for indexes 
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }
            else if(ch==')'){
                if(!st.isEmpty()){
                    st.pop();
                }
            
            else{// stack is empty 
                status[i]=true;
            }
            }
        }
        while(!st.isEmpty()){ //in string at end corresponding closed brackets not their for open brackets
            status[st.pop()]=true;
        }
    
        String res="";
        for(int i=0;i<n;i++){
            if(!status[i]){//false
                res+=s.charAt(i);
            }
        }
        return res;
    }
}