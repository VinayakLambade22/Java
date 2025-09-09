class BestTimetoBuyandSellStock_III { // Leetcode 123
     static int rec(int i, int prices[], int buyStatus, int txn , int dp[][][]) {
          if(txn==2 || i==prices.length) {
               return 0;
          }
        
          int ans=0;
       
          if(dp[i][buyStatus][txn]!=-1) {
               return dp[i][buyStatus][txn];
          }
          if(buyStatus==0) { // currenly we dont take any stock
         
               int notBuy= rec(i+1,prices, 0,txn, dp);
             
               int buy= -prices[i] + rec(i+1, prices, 1,txn, dp);
             
               ans= Math.max(notBuy,buy);
          } else { // currently we are holding a stock 
        
               int notSell = rec(i+1, prices, 1, txn, dp);
            
               int sell = prices[i] + rec(i+1,prices, 0, txn+1,  dp);
            
               ans= Math.max(notSell, sell);
          }
        
          dp[i][buyStatus][txn] =ans;
        
          return ans;
     }
     public int maxProfit(int[] prices) {
          
          int i=0,buyStatus=0;
        
          int txn=0;
        
          int dp[][][] = new int[prices.length][2][2];
        
          for(int x=0;x<prices.length;x++) {
               for(int j=0;j<2;j++) {
                    for(int k=0;k<2;k++) {
                         dp[x][j][k]=-1;
                    }
               }
          }
         
          return rec(i,prices,buyStatus,txn,dp);
     }
}