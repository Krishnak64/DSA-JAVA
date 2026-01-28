public class BinomialCofficient{
   static int factorial(int n){
    int fact = 1;
    for(int i=1;i<=n;i++){
       fact = fact*i;
    }
    return fact;
   }
   static int cofficient(int n, int r){
    if(r>n){
      return 0;
    }
    int n1 = factorial(n);
    int n2 = factorial(n-r);
    int n3 = factorial(r);
    int res = n1 / (r*(n2));
    return res;
   }
  public static void main(String[] args){
    int n = 6;
    int r = 2;
    System.out.println(cofficient(n,r));
  }
}