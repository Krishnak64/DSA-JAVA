public class MergeTwoArray{
  static void printArray(int [] arr){
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }
  static int [] merge(int [] a1 , int [] a2){
    int n1 = a1.length , n2 = a2.length;
    int [] merged = new int[n1+n2];


    int p1 = 0, p2 = 0;
    for(int i=0;i<merged.length;i++){
      int val1 ;
      if(p1 < n1){
        val1 = a1[p1];
      } else {
        val1 = Integer.MAX_VALUE;
      }
 
      int val2 ;
      if(p2 < n2){
       val2 = a2[p2];
      } else {
        val2 = Integer.MAX_VALUE;
      }

      if(val1 <= val2){
        merged[i] = val1;
        p1++;
      }
      else{
        merged[i] = val2;
        p2++;
      }
    }
    return merged;
  }
  public static void main(String[] args) {
      int [] a1 = {1, 3, 5, 7};
      int [] a2 = {2, 4, 5, 8, 10};
      int [] merged = merge(a1, a2);
      System.out.println("Merged Array is : ");
      printArray(merged);
  }
}