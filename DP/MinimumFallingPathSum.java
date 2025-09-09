class MinimumFallingPathSum {
    public int minFallingPathSum(int[][] matrix) { // Leetcode 931 Tabulation code
        int n = matrix.length;
        int m = matrix[0].length;

        // DP table to store the minimum falling path sum
        int[][] dp = new int[n][m];

        // Initialize the first row of DP table with the first row of the matrix
        for (int j = 0; j < m; j++) {
            dp[0][j] = matrix[0][j];
        }

        // Fill the DP table
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // Initialize the minimum sum to the value directly above
                int minSum = dp[i - 1][j];

                // Check the left diagonal (if exists)
                if (j - 1 >= 0) {
                    minSum = Math.min(minSum, dp[i - 1][j - 1]);
                }

                // Check the right diagonal (if exists)
                if (j + 1 < m) {
                    minSum = Math.min(minSum, dp[i - 1][j + 1]);
                }

                // Update the current cell in the DP table
                dp[i][j] = matrix[i][j] + minSum;
            }
        }

        // Find the minimum value in the last row of the DP table
        int result = Integer.MAX_VALUE;
        for (int j = 0; j < m; j++) {
            result = Math.min(result, dp[n - 1][j]);
        }

        return result;
    }
}