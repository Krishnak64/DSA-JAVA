public class BuyStock{
  public static int buySellStock(int[] prices){
    int buyprice = Integer.MAX_VALUE;
    int maxProfit = 0;
    for(int i=0;i<prices.length;i++){
      if(buyprice < prices[i]){// profit
         int profit = prices[i] - buyprice;
         maxProfit = Math.max(maxProfit,profit);
      } else { // buyprice > prices[i]
        buyprice = prices[i];
      }
    }
    return maxProfit;
  }
  public static void main(String[] args){
    int[] prices = {7,1,5,3,6,4};
    System.out.println(buySellStock(prices));
  }
}