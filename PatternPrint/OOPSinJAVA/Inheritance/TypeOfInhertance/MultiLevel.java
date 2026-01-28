public class MultiLevel{
  public static void main(String[] args) {
      Dog dobby = new Dog();
      dobby.eat();
      dobby.legs = 4;
      System.out.println("legs: " + dobby.legs);
  }
}


//Base class(parent class)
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
  int legs;
}
  
 // multi level inheritance 
 
class Dog extends Mammel{
  String breed;
}

