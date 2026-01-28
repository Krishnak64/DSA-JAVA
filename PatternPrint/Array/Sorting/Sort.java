public class Sort{
  static void bubblesort(int[] arr){ // T.C = O(n*n) in worst case and O(n*n) in best case
    int n = arr.length;
    for(int i=0;i<n-1;i++){
      for(int j=0; j<n-1-i;j++){
        if(arr[j]>arr[j+1]){
          //swap
          int temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1]= temp;
        }
      }
    }
    
    static void optimizebubblesort(int[] arr){ // T.C = O(n*n) in worst case and O(n) in best case
    int n = arr.length; 
    for(int i=0;i<n-1;i++){
      boolean swap = false;
      for(int j=0; j<n-1-i;j++){
        if(arr[j]>arr[j+1]){
          //swap
          int temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1]= temp;
          swap = true;
        }
      }
      if(swap == false){
        break;
      }
    }
  }

  public static void printArray(int[] arr){
    int n=arr.length;
    for(int i=0;i<n-1;i++){
     System.out.print(arr[i]+" ");
    }
    System.out.println();
  }
  public static void selectionSort(int[] arr){ //o(n*n)
     int n = arr.length;
     for(int i=0;i<n;i++){
      int minPos = i; //we suppose that the ith element is the minimum
      for(int j=i+1;j<n;j++){
        // finding the smaller element from the unsorted part of the array
         if(arr[j]<arr[minPos]){
          minPos = j; //if we find a smaller element, we update the position
         }
      }
      int temp = arr[minPos];
      arr[minPos] = arr[i]; //swap the minimum element with the ith element
      arr[i] = temp;
     }
  }

  public static void insertionSort(int[] arr){ //o(n*n)
    for(int i=1;i<arr.length;i++){
      int curr = arr[i];
      int prev = i-1;
      //finding out the correct pos to insert
      while(prev>=0 && arr[prev] > curr){
        arr[prev+1] = arr[prev];
        prev--;
      }
      //insertion
      arr[prev+1] = curr;
    }
  }

  static void countSort(int[] arr){
    int largest = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      largest = Math.max(largest,arr[i]);
    }

    int[] count = new int[largest+1]; // including 0 alse
    for(int i=0;i<arr.length;i++){
      count[arr[i]]++;
    }

    //sorting
    int j=0;
    for(int i=0;i<arr.length;i++){
      while(count[i] > 0){
        arr[j] = i;
        j++;
        count[i]--;
      }
    }
  }
  public static void main(String[] args) {
      int[] arr = {5,3,7,1,8,0};
      // System.out.println("Unsorted array");
      // printArray(arr);
      // System.out.println("Sorted array");
      
      //bubblesort(arr);
      // selectionSort(arr);
      // printArray(ar/[r);

      // insertionSort(arr);
      // printArray(arr);

      // inbuild function  --  v.v.imp

      // Arrays.sort(arr); // for ascending order sorting
      // printArray(arr);
      // Arrays.sort(arr,0,3);
      // printArray(arr);

      // use for direct array reverse order array
      // Arrays.sort(arr,Collection.reverseOrder());
      // printArray(arr);

      countSort(arr);
      printArray(arr);
  }
}