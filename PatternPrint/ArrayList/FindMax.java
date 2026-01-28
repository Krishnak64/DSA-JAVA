import java.util.ArrayList;

public class FindMax{
  public static void largestNo(ArrayList<Integer> l){ //O(n)
      int max = Integer.MIN_VALUE;
      for(int i=0;i<l.size();i++){
        if(l.get(i) > max){
          max = l.get(i);
        }
      }
      System.out.println("max element is :-> " + max);
  }
  public static void main(String[] args) {
      ArrayList<Integer> l = new ArrayList<>();
      l.add(1);
      l.add(6);
      l.add(9);
      l.add(2);
      l.add(7);

      largestNo(l);
  }
} 