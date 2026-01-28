import java.util.*;

public class ChocolaProblem {
  public static void main(String[] args) {
    int  n = 4, m = 6;
    Integer [] costVer = {2, 1, 3, 1, 4}; // n-1
    Integer [] costHor = {4, 1, 2}; // n-1

    // sortind in descending order
    Arrays.sort(costVer, Collections.reverseOrder());
    Arrays.sort(costHor, Collections.reverseOrder());

    int h = 0, v = 0;
    int hp = 1, vp = 1;
    int cost = 0;

    while(h < costHor.length && v < costVer.length) {
      if(costVer[v] <= costHor[h]) { // horizontal cut 
          cost += (costHor[h]*vp); // multiply by vp because one horizontal can cut multiple vertical choco
          hp++;
          h++;
      } else { // vertical cut
          cost += (costVer[v]*hp);
          vp++;
          v++; 
      }
    }

    // if any cost left in costHer
    while(h < costHor.length) {
          cost += (costHor[h]*vp); // multiply by vp because one horizontal can cut multiple vertical choco
          hp++;
          h++;
    }

    // if any cost left in costVe
    while(v < costVer.length) {
         cost += (costVer[v]*hp);
          vp++;
          v++; 
    }
    System.out.println("min cost of cuts = " +cost);
  }
}