class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> map=new HashMap<>();
        //hashmap for magazine characters
        for(char ch: magazine.toCharArray()){
            /* 
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
            */
            map.put(ch,map.getOrDefault(ch,0)+1);
            
        }
        // fetching the char from ransomNote
        for(char ch:ransomNote.toCharArray()){
            if(!map.containsKey(ch)){
                return false;
            }
            else if(map.get(ch)==0){
                return false;
            }
            else{
               map.put(ch,map.get(ch)-1);
            }
        }
        return true;
    }
}