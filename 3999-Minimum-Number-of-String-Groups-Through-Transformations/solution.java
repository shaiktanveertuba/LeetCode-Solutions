import java.util.HashSet;
import java.util.Set;

class Solution {
    public int minimumGroups(String[] words) {
        Set<String> uniqueGroups = new HashSet<>();
        
        for (String word : words) {
            // Step 1: Extract Even and Odd indexed subsequences
            StringBuilder evenBuilder = new StringBuilder();
            StringBuilder oddBuilder = new StringBuilder();
            
            for (int i = 0; i < word.length(); i++) {
                if (i % 2 == 0) {
                    evenBuilder.append(word.charAt(i));
                } else {
                    oddBuilder.append(word.charAt(i));
                }
            }
            
            // Step 2: Compute their lexicographically smallest cyclic shifts
            String minEven = getMinCyclicShift(evenBuilder.toString());
            String minOdd = getMinCyclicShift(oddBuilder.toString());
            
            // Step 3: Combine them uniquely (separated by a delimiter to avoid collisions)
            String canonicalKey = minEven + "#" + minOdd;
            uniqueGroups.add(canonicalKey);
        }
        
        // The size of the set represents the minimum number of independent groups
        return uniqueGroups.size();
    }
    
    /**
     * Finds the lexicographically smallest cyclic shift of a string in O(N) time
     * using the standard two-pointer minimal rotation algorithm.
     */
    private String getMinCyclicShift(String s) {
        if (s.isEmpty()) return "";
        int n = s.length();
        String doubled = s + s;
        int i = 0, j = 1;
        
        while (j < n) {
            int k = 0;
            while (k < n && doubled.charAt(i + k) == doubled.charAt(j + k)) {
                k++;
            }
            if (k == n) break; // All rotations are identical
            
            if (doubled.charAt(i + k) > doubled.charAt(j + k)) {
                i = Math.max(i + k + 1, j);
                j = i + 1;
            } else {
                j += k + 1;
            }
        }
        
        return doubled.substring(i, i + n);
    }
}