
import java.util.ArrayList;

public class ProblemOnMultiArrayList{

  //2nd Approach
  public static void multiDimension(ArrayList<ArrayList<Integer>> main){
    ArrayList<Integer> list1 = new ArrayList<>();
    ArrayList<Integer> list2 = new ArrayList<>();
    ArrayList<Integer> list3 = new ArrayList<>();

    for(int i=1;i<=5;i++){
      list1.add(i*1);
      list2.add(i*2);
      list3.add(i*3);
    }
    main.add(list1);
    main.add(list2);
    main.add(list3);

    System.out.println(main);
  }
  public static void main(String[] args) {
      ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
      ArrayList<ArrayList<Integer>> main = new ArrayList<>();
      
      //1st Approach

      ArrayList<Integer> list1 = new ArrayList<>();
      list1.add(1);
      list1.add(2);
      list1.add(3);
      list1.add(4);
      list1.add(4);

      mainList.add(list1);

      ArrayList<Integer> list2 = new ArrayList<>();
      list2.add(2);
      list2.add(4);
      list2.add(6);
      list2.add(8);
      list2.add(10);

      mainList.add(list2);

      ArrayList<Integer> list3 = new ArrayList<>();
      list3.add(3);
      list3.add(6);
      list3.add(9);
      list3.add(12);
      list3.add(15);

      mainList.add(list3);

      System.out.println("Main List is :-> " + mainList);

      for(int i=0;i<mainList.size();i++){
        ArrayList<Integer> currList = mainList.get(i);
        for(int j=0;j<currList.size();j++){
             System.out.print(currList.get(j) + " ");
        }
        System.out.println();
      }
      //System.out.println(mainList);

      multiDimension(main);
  }
}