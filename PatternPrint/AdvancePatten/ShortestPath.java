public class ShortestPath{
  static float getShortestPath(String str){
    int x=0,y=0;

    for(int i=0;i<str.length();i++){
      char ch = str.charAt(i);
      //north
      if(ch == 'N'){
       y++;
      }
      //south
      else if(ch == 'S'){
        y--;
      } 
      // easth
      else if(ch == 'E'){
        x++;
      }
      //west 
      else {
        x--;
      }
    }
    float shortestPath = (float)Math.sqrt(x*x + y*y); // it gives double that is why we have to convert it into float
    return shortestPath;
  }
  public static void main(String[] args){
    String str = "WNEENESENNN";
    System.out.println("shortestpath is " + getShortestPath(str));
  }
}