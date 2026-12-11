class Solution {
    public boolean isPalindrome(String s) {

        int left=0;
        int right=s.length()-1;

        while(left<right){ // outer 
        // left pointer  foralphanumeric or digit. if its not a alphanumeric is pointing
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))) 
            {
                left++;
            }
            //right pointer for is alphanumeric or digit
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))) 
            {
                right--;
            }

            // comparing left pointer char with right pointer char by converting them to lower case.
            if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        } 
        return true;
        
    }
}