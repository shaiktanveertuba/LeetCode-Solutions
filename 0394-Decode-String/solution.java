class Solution {
    public String decodeString(String s) {
        Stack<String> st=new Stack<String>();
        
        //traverse through string s
        for(char ch : s.toCharArray()){
            if(ch==']'){
                String ns="";
                while(!st.isEmpty() && !st.peek().equals("[")){ 
                    // when pop() operation is doing pakka step is checking stack is empty are not
                  // ns= st.pop(); its going to add right side but we want left side
                  ns =st.pop()+ns;
                }
                if(!st.isEmpty()){
                    st.pop();
                }
                String repcnt="";
                while(!st.isEmpty() && st.peek().matches("\\d")){
                    // macthes("//d+") what type of value u are fetching d--> digit
                    repcnt=st.pop()+repcnt;// adding repcnt to left side
                }
                int k=Integer.parseInt(repcnt);
                String decstr="";
                for(int i=0;i<k;i++){
                    decstr+=ns;
                }
                st.push(decstr);
            }
            else{// add to stack
            //st,push(ch)// in string stack we are pushing char
                st.push(String.valueOf(ch)); //so converting char into string
            }
        }
        String res="";
        for(String tos: st){
            res+=tos;
        }
        return res;
    }
}