
import java.util.ArrayList;
import java.util.Collections;

public class JobSequencingProblem {
  static class Job {
    int deadline;
    int profit;
    int id;

    public Job(int i, int d, int p) {
      id = i;
      deadline = d;
      profit = p;
    }
  }
  public static void main(String[] args) {
      int[][] jobsInfo = {{4, 20}, {1, 10}, {1, 40}, {1, 30}}; // {deadline, profit}

      ArrayList<Job> jobs = new ArrayList<>();

      for(int i=0; i<jobsInfo.length;i++) { // adding element into ArrayList
        jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1])); // deadlin = jobsInfo[i][0] , profit = jobsInfo[i][1])
      }

      // object sorting
      Collections.sort(jobs, (obj1 , obj2) -> obj2.profit - obj1.profit); //descending order sorting

      ArrayList<Integer> seq = new ArrayList<>();
      int time = 0;
      for(int i=0; i<jobs.size(); i++) {
         Job curr = jobs.get(i);
         if(curr.deadline > time ) {
          seq.add(curr.id);
          time++;
         }
      }

      // printing seq
      System.out.println("max jobs = " + seq.size());
      for(int i=0;i<seq.size();i++) {
        System.out.println(seq.get(i)+ " ");
      }
      System.out.println();
  }
}