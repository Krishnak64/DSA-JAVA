public class NoToString{
  static String[] digit = {"zero","one","two","three","four","five","six","seven","eight","nine"};
  public static void noConverterToString(int n){
    if(n==0){
      return;
    }
     int lastdigit = n % 10;
     noConverterToString(n / 10); 
     System.out.print(digit[lastdigit]+" ");
  }
  
  public static void main(String[] args) {
      noConverterToString(1947);
  }
}

