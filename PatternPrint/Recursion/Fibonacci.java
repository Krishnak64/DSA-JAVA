public class Fibonacci{
  static int fibonacciSeries(int n){// TC --> O(2^n) , SC --> O(n)
    if(n==1){
      return 1 ;
    }
    if(n==0){
      return 0 ;
    }
    int fnm1 = fibonacciSeries(n-1);
    int fnm2 = fibonacciSeries(n-2);
     int fibOfN = fnm1 + fnm2;
     return fibOfN;
  }
  public static void main(String[] args){
    int n = 5; // 0 1 1 2 3 5.........
    System.out.println(fibonacciSeries(n));
  }
}