class BestTimetoBuyandSellStockwithCooldown { // Leetcode 309
     static int rec(int i, int prices[], int buyStatus , int dp[][]) {
          if(i>=prices.length) {
               return 0;
          }
        
          if(dp[i][buyStatus]!=-1) {
               return dp[i][buyStatus];
          }
        
          int ans=0;
          if(buyStatus==0) { // currenly we dont take any stock

               int notBuy= rec(i+1,prices, 0,dp);
             
               int buy= -prices[i] + rec(i+1, prices, 1,dp);
             
               ans= Math.max(notBuy,buy);
          } else { // currently we are holding a stock 

               int notSell = rec(i+1, prices, 1,dp);
            
               int sell = prices[i] + rec(i+2,prices, 0, dp);  //because after we need the stock on the ith day then we are not allowed to buy the stock on the next day so we call for i+2
            
               ans= Math.max(notSell, sell);
          }
        
          dp[i][buyStatus] = ans;
        
          return ans;
     }
     
     public int maxProfit(int[] prices) {
          
          int i=0,buyStatus=0;
        
          int dp[][]= new int[prices.length][2];
        
          for(int k=0;k< prices.length;k++) {
               for(int j=0;j<2;j++) {
                    dp[k][j]=-1;
               }
          }
         
          return rec(i,prices,buyStatus,dp);
     }
}