public class PowerOfN{
 public static int powerOfNo(int x, int n){ // TC & SC--> O(n)
  if(n == 0){
    return 1;
  }

  return x*powerOfNo(x,n-1);
 }
 //optimize solution
 public static int optimizedPower(int x , int n){ // TC --> O(logn) , SC --> O(logn)
  if(n == 0){
    return 1;
  }
  int halfPower = optimizedPower(x, n/2);
  int halfPowersq = halfPower*halfPower;

  //n is odd
  if(n % 2 !=0){
    halfPowersq = x*halfPowersq;
  }

  return halfPowersq;
 }
  public static void main(String[] args) {
      int x = 2;
      int n = 10;
      System.out.println(powerOfNo(x, n));
      System.out.println(optimizedPower(x, n));
  }
}