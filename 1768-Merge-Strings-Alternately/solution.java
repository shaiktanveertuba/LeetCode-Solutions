class Solution {
    public String mergeAlternately(String word1, String word2) {
      StringBuilder result=new StringBuilder();
      int i=0;
      while(i<word1.length() && i<word2.length()){
        result.append(word1.charAt(i));
        result.append(word2.charAt(i));
        i++;
      }  
      while(i<word1.length()){ // if word1 letters left it going to append in last
        result.append(word1.charAt(i));
        i++;
      }
      while(i<word2.length()){
        result.append(word2.charAt(i)); // if word2 letters left it going to append in last
        i++;
      }
      return result.toString();
    }
}