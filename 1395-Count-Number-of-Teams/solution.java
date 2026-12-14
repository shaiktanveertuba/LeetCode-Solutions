class Solution {
    public int numTeams(int[] rating) {
        int n = rating.length;
        int teams = 0;

        for (int j = 1; j < n - 1; j++) {
            int leftSmaller = 0;
            int leftLarger = 0;
            for (int i = 0; i < j; i++) {
                if (rating[i] < rating[j]) {
                    leftSmaller++;
                } else if (rating[i] > rating[j]) {
                    leftLarger++;
                }
            }

            int rightSmaller = 0;
            int rightLarger = 0;
            for (int k = j + 1; k < n; k++) {
                if (rating[k] < rating[j]) {
                    rightSmaller++;
                } else if (rating[k] > rating[j]) {
                    rightLarger++;
                }
            }

            teams += (leftSmaller * rightLarger) + (leftLarger * rightSmaller);
        }

        return teams;
    }
}