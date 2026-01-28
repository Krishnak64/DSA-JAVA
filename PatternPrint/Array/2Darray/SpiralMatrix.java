public class SpiralMatrix{
  public static void printSpiral(int[][] matrix){
    int startRow = 0;
    int startCol = 0;
    int endrow = matrix.length - 1;
    int endcol = matrix[0].length - 1;

    while(startRow <= endrow && startCol <= endcol){
      //top
      for(int j=startCol;j<=endcol;j++){
        System.out.print(matrix[startRow][j]+" ");
      }

      //right
      for(int i=startRow+1;i<=endrow;i++){
        if(startRow == endrow){
          break;
        }
        System.out.print(matrix[i][endcol]+" ");
      }

      //bottom
      for(int j=endcol-1;j>=startCol;j--){
        if(startCol == endcol){
          break;
        }
        System.out.print(matrix[endrow][j]+" ");
      }

      //left
      for(int i=endrow-1;i>=startRow+1;i--){
        System.out.print(matrix[i][startCol]+" ");
      }
        startRow++;
        startCol++;
        endrow--;
        endcol--;
    }
  }
  public static void main(String[] args) {
      int[][] matrix = {{1,2,3,4},
                      {5,6,7,8},
                      {9,10,11,12},
                      {13,14,15,16}};
      printSpiral(matrix);                
      
  }
}