public class AbstractClass{
   public static void main(String[] args) {
       Horse h = new Horse();
       h.eat();
       h.walk();
       System.out.println(h.color);

       chicken c = new chicken();
       c.eat();
       c.walk();

         System.out.println();

        Mustang m = new Mustang();
        // constructor call --> Animal then  Horse then  Mustang  
   }
}

// Abstract Class
abstract class Animal{
  String color;
    // constructor
    Animal(){
         System.out.println("Animal constructor called");
        color = "brown";
    }
    void eat(){
        System.out.println("eating anything");
    }
    abstract void walk(); // abstract method --> no implementation
    // abstract method is a method that is declared without an implementation
    // abstract class is a class that cannot be instantiated and can only be subclassed
}

class Horse extends Animal{
    Horse(){
         System.out.println("Horse constructor called");
    }
    void changeColor(){
        color = "black";
    }
    void walk(){
        System.out.println("walking on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
         System.out.println(" Mustang constructor called");
    }
}
class chicken extends Animal{
    void changeColor(){
        color = "black";
    }
    void walk(){
        System.out.println("walking on 2 legs");
    }
}
