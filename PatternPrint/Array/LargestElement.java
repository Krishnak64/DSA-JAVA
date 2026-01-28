public class LargestElement{
  static int Smallest_Element(int[] arr){
    int min = Integer.MAX_VALUE;
    for(int i=0;i<arr.length;i++){
      if(arr[i] <  min){
       min = arr[i];
      }
    }
    return min;
  }

  static int Largest_Element(int[] arr){
    int max = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      if(arr[i] >  max){
       max = arr[i];
      }

    }
    return max;
  }
  public static void main(String[] args) {
      int[] arr = {1,3,5,7,9,34};
      System.out.println("Largest Element is: " + Largest_Element(arr));
      System.out.println("Smallest Element is: " + Smallest_Element(arr));
  }
}