
import java.util.*;

public class MaximumLengthChainOfPairs {
  public static void main(String [] args) {
    int[][] pairs = {{5,24}, {39, 60}, {5, 28},  {27, 40}, {50, 90}};

    Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1])); // sorting based on the second element of each pair
    int chainLen = 1; // at least one pair can be selected
    int chainEnd = pairs[0][1]; // end of the first pair
    for(int i=1;i<pairs.length;i++) {
      if(pairs[i][0] > chainEnd) { // if the first element of the current pair is greater than the end of the last selected pair
        chainLen++; // increase the chain length
        chainEnd = pairs[i][1]; // update the end of the chain to the second element of the current pair
      }
    }
    System.out.println("max length of chain of pairs: " + chainLen);
  }
}