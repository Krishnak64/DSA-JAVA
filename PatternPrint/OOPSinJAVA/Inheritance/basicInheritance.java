public class basicInheritance{
  public static void main(String[] args) {
      Fish shark = new Fish();
      shark.eat();
      shark.swing();
      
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

//Derived class(child class) or subclass--> It having all the properties of parent class beacause it is a child class

class Fish extends Animal{ // extend keyword --> It is use to take all the properties of Animal(parent) and give it to the Fish(child)
   int fins;

   void swing(){
    System.err.println("swins in water");
   }
}