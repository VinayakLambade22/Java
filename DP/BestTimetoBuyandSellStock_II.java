class BestTimetoBuyandSellStock_II { // Leetcode 122
    static int rec( int i, int buy, int prices[], int dp[][], int n) {
        if( i==n) {
            return 0;
        }
        
        if( dp[i][buy]!=-1) {
            return dp[i][buy];
        }
        
        int ans=0;
        
        if( buy==0) {
            int take = -prices[i] + rec(i+1, 1, prices, dp,n);
            int notTake = rec(i+1,0, prices, dp,n);
            
            ans = Math.max( take, notTake);
        } else { // buy==1
        
            int notSell = rec(i+1, 1, prices, dp,n);
            int sell = prices[i] + rec(i+1, 0,prices, dp,n);
            
            ans = Math.max( sell, notSell);
        }
        
        dp[i][buy]= ans;
        return ans;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int dp[][]= new int[n][2];
        
        for( int i=0;i<n;i++) {
            for( int j=0;j<2;j++) {
                dp[i][j]=-1;
            }
        }
        
        return rec( 0, 0, prices, dp, n);
    }
}