public class CopyConstructor{
      public static void main(String[] args) {
          Student s1 = new Student(); 
          s1.name = "krishna";
          s1.roll = 34;
          s1.marks[0] = 100;
          s1.marks[1] = 99;
          s1.marks[2] = 98;
        
         Student s2 = new Student(s1); // copy constructor ne s1 ki sari properties s2 me copy kar di
         s2.password = "xyz";
         s1.marks[2] = 95; // s1 marks[2] ko change kiya to  s2 ke marks[2] bhi change ho jayge only when it is call by shallow constru ctor

         for(int i=0;i<3;i++){
              System.out.println(s2.marks[i]);
         }
      }
}

class Student{
  String name;
  int roll;
  String password;
  int marks[];
 
 //Shallow copy constructor or copy constructor
 // in shollow copy --> if we change the value of one object it will also change the value of other object
 // jab hum ek object se dusre object me copy karte hai  (it is done by reference) to usme shallow copy hoti hai

//  Student (Student s1){  // copy constructor ---> s1 ki sari properties s2 me copy kar di
//     marks = new int[3];
//     this.name = s1.name; 
//     this.roll = s1.roll ;
//     this.marks = s1.marks;                                                                                                                                                                                                                                  
 //}
  
  Student(String name){ 
    marks = new int[3]; 
    this.name = name; // this keyword is use to refer the current object 
  }
 
  
  Student(int roll){
    marks = new int[3];
    this.name = name;
  } 

  //deep copy constructor
  // in deep copy --> if we change the value of one object it will not change the value of other object
  Student(Student s1){
     marks = new int[3];
    this.name = s1.name; 
    this.roll = s1.roll ;
    for(int i=0;i<3;i++){
      this.marks[i] = s1.marks[i]; // deep copy
    }
  }
                                                                        
  Student(){ 
   marks = new int[3];
  }
  
}