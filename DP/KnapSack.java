class KnapSack {  // 0/1 Knapsack problem
 
    public static int rec( int i, int W, int val[], int wt[], int dp[][], int n) {
        if( i==n || W==0) {
            return 0;
        }
        if( dp[i][W]!=-1) {
            return dp[i][W];
        }
        int ans=0, take=0, notTake=0;

        if( wt[i]>W) {
            notTake = rec( i+1, W, val, wt, dp, n);
        } else { // take or notTake 
            take = val[i] + rec( i+1, W - wt[i], val, wt, dp,n);
            notTake = rec( i+1, W, val, wt, dp, n);
        }

        ans = Math.max( take, notTake);
        dp[i][W]= ans;
        return ans;
    }
}