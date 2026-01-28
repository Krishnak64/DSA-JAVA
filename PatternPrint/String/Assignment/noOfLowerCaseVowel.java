import java.util.Scanner;
public class noOfLowerCaseVowel{
  public static int NoOfLowerVowel(String str){
     int count = 0;
      for(int i=0;i<str.length();i++){
        char ch = str.charAt(i);
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
          count++;
        }
      }
      return count;
  }
  public static void main(String[] args) {
      String str = new Scanner(System.in).nextLine();
      System.out.print(NoOfLowerVowel(str));
  }
}