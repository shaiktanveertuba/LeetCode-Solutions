class Solution {
    public int maxVowels(String s, int k) {
        int lp=0;
        int currlen=0;
        int maxlen=0;

        Set<Character> vowels=Set.of('a', 'e', 'i', 'o', 'u');

        for(int i=0;i<k;i++)
        { // fixed window size
            if(vowels.contains(s.charAt(i))) // checking char pointed by is vowel are not
            { 
                currlen++;
            }
        }
        maxlen=currlen;
        for(int rp=k;rp<s.length();rp++)
        { // rp starts from k
            if(vowels.contains(s.charAt(lp)))
            { // removing the lp char
                currlen--;
            }
            lp++;
            // seperate if conditions for checking the lp and rp both
            if(vowels.contains(s.charAt(rp)))
            { //
                currlen++;
            }
            maxlen=Math.max(maxlen,currlen);
        }
        return maxlen;
    }
}