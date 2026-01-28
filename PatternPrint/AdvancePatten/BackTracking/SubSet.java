public class SubSet{
  public static void printSubstes(String str,String ans, int idx){ //T.C-->(n*2^n) , S.C-->(n)
    //base case
    if(idx == str.length() ){
      if(ans.length()==0){
        System.out.println("null");
      } else{
          System.out.println(ans);
      }
      return;
    }
    // recursion(kaam)
    
    printSubstes(str, ans + str.charAt(idx), idx + 1); //including element(yes choice)
    printSubstes(str, ans , idx + 1); // excluding element(no choice)
    
  }
  public static void main(String [] args){
    String str = "abc";
    printSubstes(str, "", 0);
  }
}