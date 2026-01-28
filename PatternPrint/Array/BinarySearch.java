public class BinarySearch{
  static void binarysearch(int[] arr,int target,int left, int right){
     int mid = left + (right - left) / 2;
     if(left >= right){
        System.out.println("Element is not found");
        return;
     }
     if(left <= right){
      if(arr[mid] == target){
        System.out.println("Element is found at index :" +mid);
      }
      else if(arr[mid] < target){
        binarysearch(arr, target,mid+1, right);
      }
      else{
        binarysearch(arr,target,left, mid -1);
      }
     }
  }
  public static void main(String[] args){
    int[] arr  = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    int target = 9;
    int size = arr.length ;
    binarysearch(arr,target,0,size);
  }
}