
import java.util.ArrayList;

public class SwapingTwoNoInArrayList{
  public static void swap(ArrayList<Integer> l,int idx1, int idx2){
     int temp = l.get(idx1);
     l.set(idx1,l.get(idx2));
     l.set(idx2,temp);
  }
  public static void main(String[] args) {
      ArrayList<Integer> l = new ArrayList<>();
      l.add(2);
      l.add(5);
      l.add(9);
      l.add(3);
      l.add(6);

      int idx1 = 1, idx2 = 3;
      System.out.println("list before swap :-> " +l);
      swap(l, idx1, idx2);
      System.out.println("list after swap :-> " +l);
  }
}