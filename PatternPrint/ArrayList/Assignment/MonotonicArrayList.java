
import java.util.ArrayList;

public class MonotonicArrayList{
  public static boolean monotonicArrayList(ArrayList<Integer> list){
    int n = list.size();
    int count1 = 0;
    int count2 = 0;
    for (int idx = 0; idx < list.size()-1; idx++) {
        if(list.get(idx) < list.get(idx+1)){
           count1++;
        }
        if(list.get(idx) > list.get(idx+1)){
           count2++;
        }
    }
    if(count1 == n-1 || count2 == n-1){
      return true;
    }
    return false;
  }
  public static void main(String[] args) {
      ArrayList<Integer> list = new ArrayList<>();
      list.add(1);
      list.add(2);
      list.add(4);
      list.add(5);

      System.out.println(monotonicArrayList(list));

  }
}