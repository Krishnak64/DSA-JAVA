public class FunctionOvrloading{
  // function-overloading --- it is a process in which multiple same function is call in a single class and all function having same name  but having different no of parameter or datatype

  public static int sum(int a, int b){
    return a+b;
  }
   
  public static int sum(int a, int b, int c){
    return a+b+c;
  } 
  public static void main(String[] args){
    System.out.println(sum(3,5));
    System.out.println(sum(3,8,1));
  }
}