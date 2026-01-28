public class SoliRhombus{
  static void solidRhombus(int n){
    for(int i=1;i<=n;i++){
      // spaces - n-i
      for(int j=1;j<=n-i;j++){
        System.out.print(" ");
      }
      // star - n
      for(int j=1;j<=n;j++){
        System.out.print("*");
      }
      System.out.println();
     } 
  }
  static void hollor_Rhombus(int n){
    for(int i=1;i<=n;i++){
      //spaces - n-i
       for(int j=1;j<=n-i;j++){
        System.out.print(" ");
      }
      for(int j=1;j<=n;j++){
        if(i==1 || i==n || j==1 || j==n){
          System.out.print("*");
        } else{
          System.out.print(" ");
        }
      }
      System.out.println( );
    }
  }
  public static void main(String[] args) {
     int n=5;
     solidRhombus(n);
     hollor_Rhombus(n);
  }
}