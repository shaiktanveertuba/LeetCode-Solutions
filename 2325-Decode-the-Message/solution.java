class Solution 
{
    public String decodeMessage(String key, String message) 
    {
       Map<Character,Character> map=new HashMap<>();
        char currch='a';

        for(char ch:key.toCharArray()){
            if(Character.isLetter(ch) && !map.containsKey(ch)){
                map.put(ch,currch); //26 times
                currch++; // ++ on char it fetch the ascii value
        }
      }
      map.put(' ',' '); // not in string in charcter
        String res="";
        // below for loop is for decoddng one char to corresponding char
        for(char ch:message.toCharArray()){
            res+=map.get(ch);
        }
        return res;
    }
}