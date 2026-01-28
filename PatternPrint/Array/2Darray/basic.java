import java.util.Scanner;
public class basic{
  public static boolean search(int[][] arr, int key){
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[0].length;j++){
        if(arr[i][j] == key){
          System.out.println(" key is found to be at index: "+i+" "+j);
          return true;
        }
      }
    }
    return false;
  }
   
   public static int largestValue(int[][] arr){
    int max = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[0].length;j++){
        if(arr[i][j] > max){
          max = arr[i][j];
        }
      }
    }
    return max;
   }

   public static int smallestValue(int[][] arr){
    int min = Integer.MAX_VALUE;
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[0].length;j++){
        if(arr[i][j] < min){
          min = arr[i][j];
        }
      }
    }
    return min;
   }
  public static void main(String[] args){
    int[][] arr = new int[3][3];
    Scanner sc = new Scanner(System.in);

    int n = arr.length;
    int m = arr[0].length;
    //taking input
    for(int i=0;i<n;i++){
      for(int j=0;j<m;j++){
        arr[i][j] = sc.nextInt();
      }
    }
  
   // taking output
   for(int i=0;i<n;i++){
      for(int j=0;j<m;j++){
        System.out.print(arr[i][j] + " ");
      }
      System.out.println();
    }
    search(arr, 5);
    System.out.println(largestValue(arr));
    System.out.println(smallestValue(arr));
  }
   
}