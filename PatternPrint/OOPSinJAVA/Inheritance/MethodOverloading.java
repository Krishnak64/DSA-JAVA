public class MethodOverloading{
   public static void main(String[] args) {
      Calculator c = new Calculator();
      System.out.println(c.sum(10, 20)); // int sum(int a, int b)
      System.out.println(c.sum(10.5f, 20.5f)); // float sum(float a, float b)
      System.out.println(c.sum(10, 20, 30)); // int sum(int a, int b, int c)  
                                            
      
   }
}

class Calculator{
    // Method Overloading
    // Same method name with different parameters
   int sum(int a, int b){
     return a + b;
   }

   float sum(float a, float b){
      return a + b;
   }

   int sum(int a, int b, int c){
      return a + b + c;
   }
}