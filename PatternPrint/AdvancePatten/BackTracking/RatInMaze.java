public class RatInMaze{
  public static void printPath(int [][] maze,int sr,int sc,int er,int ec,String s, boolean[][] isVisited){
    //base case
    if(sr<0 || sc<0) return;
    if(sr>er || sc>ec){
       return;
    }
    if(sr==er && sc==ec){
      System.out.println(s);
      return;
    }
    //recursion
     if(maze[sr][sc]==0) return;
     if(isVisited[sr][sc]==true) return ;
     //check
     isVisited[sr][sc]=true;
     //go down
     printPath(maze,sr+1,sc,er,ec,s + "D",isVisited);
     // go right
     printPath(maze,sr,sc+1,er,ec,s + "R",isVisited);
     //go left
     printPath(maze,sr,sc-1,er,ec,s + "L",isVisited);
     //go up
     printPath(maze,sr,sc-1,er,ec,s + "U",isVisited);
     isVisited[sr][sc]=false;
  
  }
  public static void main(String [] args){
    int [][] maze = {{1,0,0,0},
                     {1,1,0,1},
                     {0,1,1,0},
                     {1,1,1,1}};
    int n = maze.length;                 
    boolean[][] isVisited = new boolean[n][n];                  
    printPath(maze,0,0,maze.length-1,maze.length-1,"",isVisited);                 
  }
}