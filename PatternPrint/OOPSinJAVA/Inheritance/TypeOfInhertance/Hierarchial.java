public class Hierarchial{
  public static void main(String[] args) {
      Bird b = new Bird();
      b.fly();
  }
}

class Animal {
  String color;

  void eat(){
    System.err.println("eating...");
  } 

  void breath(){
    System.err.println("breath...");
  } 
}

//Derived class(child class) 

class Mammel extends Animal{
  void walk(){
    System.out.println("walk");
  }
} 

class Fish extends Animal{
  void swim(){
    System.out.println("swim");
  }
}

class Bird extends Animal{
  void fly(){
    System.out.println("fly");
  }
}