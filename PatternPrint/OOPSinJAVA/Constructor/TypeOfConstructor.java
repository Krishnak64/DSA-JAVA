public class TypeOfConstructor{
   public static void main(String[] args) {
       Student s1 = new Student("krishna"); 
       System.out.println(s1.name);
       Student s2 = new Student();
       Student s3 = new Student(43);
       // Student s4 = new Student("krishna",34);  // this type of multiple different parameterized constructor dosn't exist

   }
}

class Student{
  String name;
  int roll;

  // when multiple constructor exist in a class with different parameter is called constructor overloading and it is an example of polymorphism

  //1.Parameterized
  //constructor 1
  Student(String name){  
    this.name = name; // this keyword is use to refer the current object 
  }
 
  //constructor 2
  Student(int roll){
    this.name = name;
  }

  //2.Non-Parameterized
  //constructor 3                                                                           
  Student(){ 
    System.out.println("constructor is called...");
  }
  //3.copy constructor
}