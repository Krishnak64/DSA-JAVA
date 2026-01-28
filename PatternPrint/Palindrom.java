public class Palindrom{
  public static void main(String[] args){
    int n = 121;
    int originalNum = n;
    int reverseNum = 0;
    while(n>0){
      int lastDigit = n % 10;
      reverseNum = reverseNum * 10 + lastDigit;
      n = n / 10;
    }
    if(originalNum == reverseNum){
      System.out.println("Number is Plaindrom");
    }
    else{
      System.out.println("Number is not Plaindrom");
    }
  }
}