
public class BestTimeToBuyAndSellStock {
  public static void main(String [] args) {
    int [] price = {7, 1, 5, 3, 6, 4};

    int n = price.length;
    int buy = price[0], max_profit = 0;

    for(int i=1;i<n;i++) {
      if(price[i] < buy) {
         buy = price[i] ;
      } else if(price[i] - buy > max_profit) {
        max_profit = price[i] - buy;
      }
    }
    System.out.println("max_profit : " +max_profit);
  }
}