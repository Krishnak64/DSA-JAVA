public class SumOfN{
  public static int Sum(int n){ //TC --> O(n) , SC --> O(n)
    if(n==1){
      return 1;
    }
    int s = n + Sum(n-1);
    return s;
  }
  public static void main(String[] args) {
      int n=10;
      System.out.println(Sum(n));
  }
}