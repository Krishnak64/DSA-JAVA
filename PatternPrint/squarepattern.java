import java.util.Scanner;
public class squarepattern{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the no of square side : ");
    int n = sc.nextInt();
    // for(int i=1;i<=n;i++){
    //   for(int j=n;j>=1;j--){
    //     System.out.print("*");
    //   }
    //   System.out.println();
    // }

           // OR
           
    for(int i=1;i<=n;i++) {
      for(int j=1;j<=n;j++) {
        System.err.print("*");
      }
      System.err.println("");
    }
  }
}