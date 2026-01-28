import java.util.ArrayList;
public class PairSum1{
  //Approach 1 --> Brute Force
  public static void pairSum(ArrayList<Integer> list, int target){ //O(n^2)
    for(int i=0;i<list.size();i++){ // loop use for pairing
      for(int j=i+1;j<list.size();j++){
          if((list.get(i) + list.get(j)) == target){
            System.out.println("Required result :-> " + list.get(i) +" "+ list.get(j));
          }
      }
    }
  }
  // Approach 2
  // optimize approach --> pointer approach
  public static boolean optimizePairSum(ArrayList<Integer> list, int target){ // O(n)
      int lp=0;
      int rp = list.size() - 1;
      while(lp < rp){
        // case 1 : greater
       if((list.get(lp) + list.get(rp)) > target){ 
        rp--;
       }
        // case 2 : smaller
        else if((list.get(lp) + list.get(rp)) < target){
        lp++;
       } 
       // case 3 : equal
       else {
            return true;
       }
      }
      return false;
  } 
   public static void main(String[] args) {
      ArrayList<Integer> list = new ArrayList<>();
      list.add(1);
      list.add(2);
      list.add(3);
      list.add(4);
      list.add(5);
      list.add(6);
      int target = 5; 

      pairSum(list, target);
      System.out.println(optimizePairSum(list, target));
  }
}