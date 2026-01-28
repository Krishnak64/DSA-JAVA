public class QuickSort{
  // Time complexity: O(nlogn)
  
  //Important point --> Worst case occurs when pivot is always the smallest or largest element , O(n^2)
  static void printArray(int[] arr){
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i] +" ");
    }
    System.out.println();
  }
  static void quickSort(int[] arr, int si, int ei){
    if(si>=ei){
      return;
    }
    //last element
    int pIdx = partition(arr,si,ei);
    quickSort(arr, si , pIdx - 1);// left
    quickSort(arr, pIdx, ei);//right
  }
  static int partition(int arr[], int si, int ei){
    int pivot = arr[ei];
    int i = si - 1; // to make place for elements smaller than pivat
    for(int j=si;j<ei;j++){
      if(arr[j] <= pivot){
        i++;
        //swap 
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
      }
    }
    i++;
    int temp = pivot;
    arr[ei] = arr[i]; // not write pivot = arr[i]
    arr[i] = temp;
    return i;

  }
  public static void main(String[] args) {
      int[] arr = {4,1,7,2,9,4,8};
      quickSort(arr,0,arr.length-1);
      printArray(arr);
  }
}