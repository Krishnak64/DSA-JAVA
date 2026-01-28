public class PrimeNumber{
  public static boolean isPrime(int n){
    if(n == 2){
    return true;
  }
  for(int i=2;i<=Math.sqrt(n);i++){ // square root is use for optimization
    if(n % i==0){
      return false;
    }
  }
  return true;
  }


  static void primeInRange(int n){
    for(int i=2;i<=n;i++){
      if(isPrime(i)){ // true
        System.out.println(i + " ");
      }
    }
    System.out.println();
  }
  public static void main(String[] args){
   primeInRange(20);
  }
} 