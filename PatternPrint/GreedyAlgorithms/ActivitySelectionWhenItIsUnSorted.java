import java.util.*;
public class ActivitySelectionWhenItIsUnSorted {
     public static void  main(String [] args) {
    int [] start = {1, 3, 0, 5, 8, 5}; // start time of activities
    int [] end = {2,4,6,7,9,9}; //end time of activities,if it is not sorted

    // storing the activities in a 2D array
    int [][] activities = new int[start.length][3];
    for(int i=0;i<start.length;i++) {
      activities[i][0] = i;  // storing index
      activities[i][1] = start[i];
      activities[i][2] = end[i];
    }

    // sorting the activities based on end time
    // Lambda interface --> shortform ( Comparator.comparingDouble(o -> o[1]) )
    Arrays.sort(activities, Comparator.comparingDouble(o -> o[2])); // sorting based on the ending element


    // end time basic sorted
    int maxAct = 0;
    ArrayList<Integer> ans = new ArrayList<>();

    // 1st activity
    maxAct = 1;
    ans.add(activities[0][0]); // storing index
    int lastEnd = activities[0][2]; // storing first end element
    for(int i=1;i<end.length;i++) {
      // if start time of current activity is greater than or equal to last end time
      if(activities[i][1] >= lastEnd) { // activities[i][1] contains starting array element
        maxAct++;
        ans.add(activities[i][0]); // add the index of the activity
        lastEnd = activities[i][2]; // storing ending time
      }
    }
    System.out.println("Maximum number of activities: " + maxAct);
    for(int i=0;i<ans.size();i++) {
      System.out.println("A" + ans.get(i));
    }
   }
}