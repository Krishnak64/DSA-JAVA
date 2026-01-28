public class Question{
  public static void main(String[] args) {
      Student s = new Student();
      s.name = "John";
      System.out.println("Student Name: " + s.name);
  }   
}
 class Student{
    String name;
    int marks;

 }