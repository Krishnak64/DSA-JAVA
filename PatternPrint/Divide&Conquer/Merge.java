public class Merge{
  public static void printArray(int[] arr){
    for(int i=0; i<arr.length; i++){
      System.out.print(arr[i]+" ");
    }
    System.out.println();
  }
  public static void mergeSort(int[] arr, int si, int ei){ //T.C --> O(nlog(n)), S.C --> O(n)
    if(si>=ei){
      return;
    }
    int mid = si + (ei - si)/2;
    mergeSort(arr, si, mid);
    mergeSort(arr, mid + 1, ei);
    merge(arr, si, mid, ei);
  }
  public static void merge(int[] arr, int si, int mid, int ei){
    int[] temp =  new int[ei-si+1];
    int i = si;//starting index of left part
    int j = mid + 1;//starting index of right part
    int k = 0;//starting index of temp array
    while(i <= mid && j<= ei){
      if(arr[i]  < arr[j]){
        temp[k++] = arr[i++];
      } else {
        temp[k++] = arr[j++];
      }
    }

    //left part ke remaining element
    while(i <= mid){
      temp[k++] = arr[i++];
    }

    //right part ke remaining element
    while(j<=ei){
      temp[k++] = arr[j++];
    }

    //copy temp array to original array
    for(k=0, i=si; k<temp.length; k++, i++){
      arr[i] = temp[k];
    }
  }
  public static void main(String[] args) {
      int arr[] = {4,8,1,0,6,7,3};
      mergeSort(arr, 0, arr.length-1);
      printArray(arr);
  }
}