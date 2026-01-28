
import java.util.*;

// Classical Problem
public class FractionalKnapsack {
  public static void main(String [] args) {
    int [] val = { 60,100,120};
    int [] weight = {10, 20, 30};
    int w =50;

    double [][] ratio = new double[val.length][2];
    // 0th col => idx; 1st col => ratio

    for(int i=0; i<val.length;i++) {
      ratio[i][0] = i; // contains index of the item
      ratio[i][1] = val[i]/(double)weight[i]; // contains ratio
    }

    //sorting in ascending order
    Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1])); // array sorted according to ratio[i][1] = val[i]/(double)weight[i]

    int capacity = w;
    int finalVal = 0;
    for(int i=ratio.length-1; i>=0; i--){
      int idx = (int)ratio[i][0]; // getting max idx value
      if(capacity >= weight[idx]) { // include full item
        finalVal += val[idx];
        capacity -= weight[idx];
      } else {
        // include fractional item
        finalVal += (ratio[i][1] * capacity); // adding the value of the fractional item
        capacity = 0; // knapsack is full
        break; // no need to check further
      }
    }
    System.out.println("Maximum value in Knapsack = " + finalVal);
  }
}