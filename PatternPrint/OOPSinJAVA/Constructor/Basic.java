public class Basic{
   public static void main(String[] args) {
       Student s1 = new Student("krishna"); // creating an object of Student class
       System.out.println(s1.name);
       Student s2 = new Student(); // java create default constructor when we are not creating constructor in class

   }
}

class Student{
  String name;
  int roll;

  // Parameterized
  Student(String name){ // constructor with parameter need to pass a parameter value in default constructor like in s1 , value is krishna
    this.name = name; // this keyword is use to refer the current object 
  }


  //Non-Parameterized
  Student(){ // constructor without parameterized desnot required to pass parameter in default constructor like in s2
    System.out.println("constructor is called...");
  }
}