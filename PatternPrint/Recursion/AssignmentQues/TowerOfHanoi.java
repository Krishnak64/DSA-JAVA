public class TowerOfHanoi{
  public static void TOH(int n, char A, char B, char C){ //src , helper, dest
    if(n==0){
      return;
    }

    TOH(n-1, A, C, B); // A to B transfer using C , transfering n-1 disk from sour to dest , helper become dest and dest become helper
    System.out.println(A+" to "+C);
    TOH(n-1, B, A, C); //B to C transfer using A , helper become src and src become helper
  }
  public static void main(String[] args) {
      TOH(3, 'A', 'B', 'C');
  }
}