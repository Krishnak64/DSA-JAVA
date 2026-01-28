public class AssignmentQues{
  // 1. swap two no withut using third variable
  static void swap(int a, int b){
    //1  approach

    //  a = a + b;
    //  b = a - b;
    //  a = a - b;
    //  System.out.println("no a and b after swap : "+a +" "+b);

    // 2nd approach
    a = a^b;
    b = a^b;
    a = a^b;
    System.out.println("no a and b after swap : "+a +" "+b);
  }
  public static void convertUpperCaseToLowerCase(){
    for(char ch='A';ch<='Z';ch++){
      System.out.println((char)(ch | ' ')); // ' ' --- space having ascii value 32
    }
  }
  public static void main(String[] args) {
      swap(5, 10);
      convertUpperCaseToLowerCase();
  }
} 