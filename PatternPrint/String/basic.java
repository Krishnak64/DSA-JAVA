import java.util.Scanner;
public class basic{
  static void printLetter(String str){
    for(int i = 0;i <str.length();i++){
      System.out.print(str.charAt(i) +" ");
    }
  }
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      char[] arr = {'q','a','f'};

      String str = "abcd";
      String str2 = new String("krishna");

      //String are immaturable

      // String name = sc.nextLine();
      // System.out.println(name);
      // System.out.println(name.length());

      //concatination

      String firstname = "krishna";
      String lastname = "sharma";
      String fullname = firstname + " " + lastname;

      //charAt ---- it is use to get the character at a specific index ,like index use in array

       //System.out.println(fullname.charAt(0));

       printLetter(fullname);

       String s1 = "krishna";
       String s2 = "krishna";
       String s3 = new String("krishna");

       //equals is use for knowing string is eual or not
       if(s1.equals(s3)){
         System.out.println("equal");
       }
  }
}