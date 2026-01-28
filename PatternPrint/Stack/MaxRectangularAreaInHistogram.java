import java.util.*;
public class MaxRectangularAreaInHistogram{ // T.C: O(n), S.C: O(n)
  public static void MaxArea(int [] arr){
    int maxArea = 0;
    int n = arr.length;
    int [] nsr =  new int[n]; // next smaller right
    int [] nsl =  new int[n]; // next smaller left

    // Step 1: Calculate next smaller right
    Stack<Integer> s = new Stack<>();
    
    for(int i=arr.length - 1;i>=0;i--){
      while(!s.isEmpty() && arr[s.peek()] >= arr[i]) {
        s.pop();
      }
      if(s.isEmpty()) {
        nsr[i] = n; // if stack is empty, no smaller element found
      } else {
        nsr[i] = s.peek(); // peek gives us the index of the next smaller element
      }
      s.push(i); // push current index onto stack
    }


    // Step 2: Calculate next smaller left

    s = new Stack<>();
    
    for(int i=0;i<n;i++){
      while(!s.isEmpty() && arr[s.peek()] >= arr[i]) {
        s.pop();
      }
      if(s.isEmpty()) {
        nsl[i] = -1; // if stack is empty, no smaller element found
      } else {
        nsl[i] = s.peek(); // peek gives us the index of the next smaller element
      }
      s.push(i); // push current index onto stack
    }

    // Step 3: Calculate maximum area

    for(int i=0;i<n;i++){
      int height = arr[i];
      int width = nsr[i] - nsl[i] - 1; // width is the distance between next smaller right and next smaller left
      int area = height * width;
      maxArea = Math.max(maxArea, area);
    }

    System.out.println("Maximum rectangular area in histogram: " + maxArea);

  }  public static void main(String[] args) {
       int [] arr = {2,1,5,6,3}; // height of histogram bars
       MaxArea(arr); // Output: Maximum rectangular area in histogram: 10
  }
}