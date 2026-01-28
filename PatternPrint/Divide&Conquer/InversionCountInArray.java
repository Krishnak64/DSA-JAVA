public class InversionCountInArray{
  static int inversionCount(int arr[]) {
        int invertCount = 0;
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i] > arr[j]){
                    invertCount++;
                }
            }
        }
        return invertCount;
        
    }  public static void main(String[] args) {
      int [] arr = {1, 20, 6, 4, 5};
      int count = inversionCount(arr);
      System.out.println("Inversion Count is " + count);
  }
}