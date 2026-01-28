public class Decreasing{
   static void Decreasing(int n){
      if(n == 1){
        System.err.println(1);
          return;
      }
      System.out.print(n +" ");
      Decreasing(n - 1);
   }

   static void Increasing(int n){
      if(n == 1){
        System.err.println(1);
          return;
      }
      Increasing(n - 1);
      System.out.print(n + " ");
   }
  public static void main(String[] args) {
      int n=7;
      Decreasing(n);
      System.err.println();
      Increasing(n);
  }
}