class Solution {
    public int getSum(int a, int b) {
      while (b != 0) {
        int carry = a & b;     // Find the carry bits
        a = a ^ b;             // Add without carry
        b = carry << 1;        // Shift the carry left
    }
    return a; 
}
}