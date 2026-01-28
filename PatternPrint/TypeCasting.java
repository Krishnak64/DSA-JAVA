public class TypeCasting{
  public static void main(String[] args){
    // type casting --- conversion of one data type to another
    float f = 10.5f;
    //int i = f; // it will give error because we  convert from float to int or high to low( data loss occure)
    int i = (int)f; // type cast , no error occure ,, explicitly conversion
    System.out.println("float value: " + i);

   
    // character to int conversion
    char ch = 'a';
    System.out.println((int)ch); // value of 'a' is 97
    int num = ch; // implicit conversion
    System.out.println("char value: " + num); // ASCII value of 'a' is 97
    System.out.println('c'-'a');
  }
}