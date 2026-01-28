public class Factorial{
  public static int factorialNo(int n){ // TC--> O(N) , SC--> O(N)
    if(n==0){
      return 1;
    }
    return n*factorialNo(n-1);
  }
  public static void main(String[] args) {
      int n=5;
      System.out.println(factorialNo(n));
  }
}