 public class FriendPairing{
  public static int friendsPairing(int n){
    if(n==0 || n==1){
      return n;
    }
    //choice
    //singe
    int fnm1 = friendsPairing(n-1);

    //pairing
    int fnm2 = friendsPairing(n-2);
    int pairWay = (n-1)*fnm2;// n-1 refers for individual choices

    //totWays
    int totWay = fnm1 + pairWay;
    return totWay;
  }
  public static void main(String[] args) {
      System.out.println(friendsPairing(3));
  }
}