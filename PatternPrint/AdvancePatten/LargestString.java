public class LargestString{
  public static void main(String[] args){
    String[] fruits = {"apple","mango","banana"};

    String largest = fruits[0];
    for(int i=1;i<fruits.length;i++){
      if(largest.compareTo(fruits[i]) < 0){ // compareTo is use for compairing character 
      largest = fruits[i];
      }
    }
    System.out.println(largest);
  }
  
}