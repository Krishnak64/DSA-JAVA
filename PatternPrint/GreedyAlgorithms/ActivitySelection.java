import java.util.*;
public class ActivitySelection {
   public static void  main(String [] args) {
    int [] start = {1, 3, 0, 5, 8, 5};
    int [] end = {2,4,6,7,9,9}; // given sorted

    // end time basic sorted
    int maxAct = 0;
    ArrayList<Integer> ans = new ArrayList<>();

    // 1st activity
    maxAct = 1;
    ans.add(0); // 0th index activity
    int lastEnd = end[0];
    for(int i=1;i<end.length;i++) {
      // if start time of current activity is greater than or equal to last end time
      if(start[i] >= lastEnd) {
        maxAct++;
        ans.add(i); // add the index of the activity
        lastEnd = end[i]; // update last end time
      }
    }
    System.out.println("Maximum number of activities: " + maxAct);
    for(int i=0;i<ans.size();i++) {
      System.out.println("A" + ans.get(i));
    }
   }
}