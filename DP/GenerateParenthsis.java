import java.util.Arrays;

public class GenerateParenthsis { // Leetcode 22
    static int countValidParenthesis(int[][] dp, int open, int total, int n) {
        if(total == 2*n) {
            return 1;
        }

        if(dp[open][total] != -1) {
            return dp[open][total];
        }

        int ans =0;
        if(open < n) {
            ans+=countValidParenthesis(dp, open+1, total+1, n);
        }

        if((total-open)< open) {
            ans+=countValidParenthesis(dp, open, total+1, n);
        }
        dp[open][total] = ans;
        return ans;
    }

    public static void main(String[] args) {  
        int n=3;
        
        int[][] dp = new int[n+1][2*n+1];

        for(int i=0; i<=n; i++) {
            Arrays.fill(dp[i], -1);
        }
        
        int ans = countValidParenthesis(dp, 0, 0, n);
        System.out.println(ans);
    }
}
