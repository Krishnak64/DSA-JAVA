public class Butterfly{
  public static void main(String[] args){
    int n=5;
    // 1st half
    for(int i=1;i<=n;i++){
      // star - i
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      // spaces - 2*(n-i)
      for(int j=1;j<=2*(n-i);j++){
        System.out.print(" ");
      }
      // star - i
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      System.out.println();
    }

    // 2nd half
    for(int i=n;i>=1;i--){
      // star - i
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      // spaces - 2*(n-i)
      for(int j=1;j<=2*(n-i);j++){
        System.out.print(" ");
      }
      // star - i
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      System.out.println();
    
    }

// for(int i=1;i<=5;i++) {
//   for(int j=1;j<=5-i;j++) {
//       System.err.print(" ");
//   }
// 
//   for(int j=1;j<=i;j++) {
//      System.err.print("*");
//   }
//    System.err.println();
// }

  }  
}