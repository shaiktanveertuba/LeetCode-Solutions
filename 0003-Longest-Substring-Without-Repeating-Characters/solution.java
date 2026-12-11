class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set =new HashSet<>(); // 
        
        int maxlen=0;
        
        int lp=0;
        int currlen=0;

        for(int rp=0; rp<s.length();rp++){
            // if i use if condition one test case fail. 
            while(set.contains(s.charAt(rp))){ //checks for char of rp present in set ?
    //char of rp present then remove that rp char from set and increase lp and decrease currlen.
                set.remove(s.charAt(lp));
                lp++;
                currlen--;
            }
            set.add(s.charAt(rp)); // when rp char not present in set 
            
            // here no need to update the rp
            currlen++;
            maxlen=Math.max(currlen,maxlen);
        }
        return maxlen;
    }
}