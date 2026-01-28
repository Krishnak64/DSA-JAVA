public class DecimalToBinary{
  static void DecToBin(int n){
    int pov = 0;
    int result = 0;
    while(n > 0){
      int lastDigit = n % 2;
      result  += Math.pow(10,pov)*lastDigit;
      pov++;
      n = n/2; 
    }
    System.out.println("result is : " +result);
  }
  public static void main(String[] args){
    DecToBin(7);
  }
}