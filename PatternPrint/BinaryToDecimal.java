public class BinaryToDecimal{
  static void binTodec(int binNum){  
    int pov = 0;
    int decNum = 0;

    while(binNum > 0){
      int lastDigit = binNum % 10;
      decNum += (lastDigit * (int)Math.pow(2,pov));
      pov++;
      binNum = binNum / 10;
    }
    System.out.println("decimal of binary number is " + decNum);
  }
   public static void main(String[] args){
      binTodec(1101);
   }
}