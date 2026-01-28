public class Occurrence{
  public static int firstOccurrence(int[] arr, int key ,int i){
    if(i == arr.length){
      return -1;
    }
    if(arr[i] == key){
      return i;
    }
    return firstOccurrence(arr, key, i+1);
  }

  public static int lastOccurrence(int[] arr, int key ,int i){
    if(i == arr.length){
      return -1;
    }
    int isFound = lastOccurrence(arr, key, i+1);
    if(isFound == -1 && arr[i] == key){
      return i;
    }
    return isFound;
  }
  public static void main(String[] args) {
      int[] arr = {5,7,3,8,3,7};
      int key = 3;
      System.out.println(firstOccurrence(arr, key, 0));
      System.out.println(lastOccurrence(arr, key, 0));
  }
}