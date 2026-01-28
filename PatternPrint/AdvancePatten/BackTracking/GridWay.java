public class GridWay{
  // only right and dow movement is allow
  //Approach 1
  public static int totalGridWays(int [][] grid, int sr, int sc,int er, int ec){ //T.C --> 0(2^(n+m))
    //base case
     if(sr>er || sc>ec) return 0;
        if(sr==er && sc==ec){
          
          return 1;
        }
    //recursive 
    // down move
   int count1= totalGridWays(grid, sr+1, sc, er, ec);
    //right move
    int count2 = totalGridWays(grid, sr, sc+1, er, ec);
    int c = count1 + count2;
    return c;
  }

  //Approach 2
  
   public static void main(String[] args) {
    int n=3;
    int m=2;
       int [][] grid = new int[n][m];
       
       System.out.println(totalGridWays(grid, 0, 0, n-1,m-1));
   }
}