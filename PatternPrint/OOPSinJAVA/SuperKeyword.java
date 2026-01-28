public class SuperKeyword{
   public static void main(String[] args) {
       Horse h = new Horse();
       System.out.println(h.color);
   }
}

class Animal{
  String color;
   Animal(){
      System.out.println("Animal constructor called");
   }
}
class Horse extends Animal{
   Horse(){
      super(); // calls the constructor of the parent class and java automatically adds it if not present only in case of null argument in
      // the parent class constructor
      super.color = "black"; // calls the color variable of the parent class
      System.out.println("Horse constructor called");
   }
}