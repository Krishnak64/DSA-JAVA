public class AssignmentArray{
  // Q--1 return true if multiple same value does array have
  static boolean AtleastTwice(int[] arr){
    int count = 0;
    for(int i=0;i<arr.length;i++){
      for(int j=i;j<arr.length;j++){
           if(arr[i] == arr[j]){
            count++;
           }
      }
    }
    if(count >=2) {
      return true;
    }
    else{
      return false;
    }
  }
  public static void main(String[] args){
   int[] nums = {1,1,1,3,3,4,3,2,2,4};
   System.out.println(AtleastTwice(nums));
  }
}