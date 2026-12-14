class Solution {
    public boolean[] transformStr(String s, String[] strs) {
       int n = s.length();
        int totalOnesS = 0;
        int[] prefixOnesS = new int[n];
        
        // Step 1: Precompute prefix '1' counts for string s
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                totalOnesS++;
            }
            prefixOnesS[i] = totalOnesS;
        }
        
        int totalZerosS = n - totalOnesS;
        boolean[] ans = new boolean[strs.length];
        
        // Step 2: Validate each string pattern
        for (int idx = 0; idx < strs.length; idx++) {
            String t = strs[idx];
            int fixedZeros = 0;
            int fixedOnes = 0;
            int totalQuestions = 0;
            
            for (int i = 0; i < n; i++) {
                char ch = t.charAt(i);
                if (ch == '0') fixedZeros++;
                else if (ch == '1') fixedOnes++;
                else totalQuestions++;
            }
            
            int neededZeros = totalZerosS - fixedZeros;
            int neededOnes = totalOnesS - fixedOnes;
            
            // If total counts don't align with wildcards, it's impossible
            if (neededZeros < 0 || neededOnes < 0 || (neededZeros + neededOnes) != totalQuestions) {
                ans[idx] = false;
                continue;
            }
            
            int fixedOnesUpToI = 0;
            int questionsUpToI = 0;
            boolean possible = true;
            
            for (int i = 0; i < n; i++) {
                char ch = t.charAt(i);
                if (ch == '1') {
                    fixedOnesUpToI++;
                } else if (ch == '?') {
                    questionsUpToI++;
                }
                
                // Number of wildcards remaining after index i
                int remainingQuestions = totalQuestions - questionsUpToI;
                
                // Minimum '1's that MUST be placed in prefix t[0..i]
                int minOnesT = fixedOnesUpToI + Math.max(0, neededOnes - remainingQuestions);
                
                // If the absolute minimum required '1's exceeds s's budget, it fails
                if (minOnesT > prefixOnesS[i]) {
                    possible = false;
                    break;
                }
            }
            
            ans[idx] = possible;
        }
        
        return ans;
    }
}