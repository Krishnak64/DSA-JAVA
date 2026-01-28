
import java.util.ArrayList;

public class BasicOperation{
  public static void main(String[] args) {
    //ClassName ObjectName = new ClassName();
      ArrayList<Integer> list = new ArrayList<>();
      ArrayList<String> l = new ArrayList<>();
      list.add(1); //O(n)
      list.add(2);
      list.add(3);
      list.add(4); //O(n)
      list.add(5);
      list.add(6);
      
      list.add(2,9); // list.add(index,value); O(n)

      //printing the arraylist 
      System.out.println(list);
      
      // Get Operation -- O(1)
      int element = list.get(2);
      System.out.println(element);

      //Delete -- O(n)
      list.remove(2);
      System.out.println(list);

      //set -- use to change value
      list.set(2,10);
      System.out.println(list);

      //contain
      System.out.println(list.contains(1));
      System.out.println(list.contains(11));

      //size
      System.out.println(list.size()  );
           
      //printing the arraylist
      for(int i=0;i<list.size();i++){
           System.out.print(list.get(i));
      }     
  }
}