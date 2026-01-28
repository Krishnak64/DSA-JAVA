
import java.util.ArrayList;

public class ContainerWithMostWater{
  // Brute Force Approach (1 Approach)
  public static int storeWater(ArrayList<Integer> height){
    int maxWater = 0;
    // bruteforce approach
    for(int i=0;i<height.size();i++){
      for(int j=i+1;j<height.size();j++){ // O(n^2)
        int ht = Math.min(height.get(i),height.get(j)); // use to find min height
        int width = j - i;
        int currWater = ht * width;
        maxWater = Math.max(maxWater,currWater);
      }
    }
    return maxWater;
  }

 // 2 pointer Approach
 public static int waterStore(ArrayList<Integer> height){
  int maxWater = 0;
  int lp = 0; 
  int rp = height.size()-1;


  while(lp < rp){
    // calculating water area
    int ht = Math.min(height.get(lp),height.get(rp));
    //width
    int width = rp - lp;
    //area
    int currWater = ht*width;
    maxWater = Math.max(maxWater,currWater);

    // update pointer
    if(height.get(lp) < height.get(rp)){
      lp++;
    } else {
       rp--;
    }
  }
  return maxWater;
 }
  public static void main(String[] args) {
      ArrayList<Integer> height = new ArrayList<>();
      // 1, 8, 6, 2, 5, 4, 8, 3, 7
      height.add(1);
      height.add(8);
      height.add(6);
      height.add(2);
      height.add(5);
      height.add(4);
      height.add(8);
      height.add(3);
      height.add(7);

    System.out.println("Maximum amount of water that can be store :-> " + storeWater(height));

    System.out.println("Maximum amount of water that can be store by two pointer approach :-> " + waterStore(height));
  }
}