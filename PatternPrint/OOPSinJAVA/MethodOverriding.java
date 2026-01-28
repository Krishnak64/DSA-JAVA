public class MethodOverriding{
  public static void main(String[] args) {
      Deer d = new Deer();
      d.eat(); // eating grass
  }
}

// Method Overriding
class Animal{
  void eat(){
    System.out.println("eating anything");
  }
}

class Deer extends Animal{
  void eat(){
    System.out.println("eating grass");
  }
}