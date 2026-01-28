import java.util.Scanner;
public class reverseofnum{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
   System.out.println("Enter the number : ");
   int n = sc.nextInt();
   int rev=0;
   int rem;
   while(0<n){
    rem = n % 10;
    rev = rev*10 + rem;
    n = n / 10;
    
  }
  System.out.println("Reverse of a number is : 06" + rev);
   }
   
}