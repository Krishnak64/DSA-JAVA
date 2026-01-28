public class Permutation{
  public static void findPermutation(String str, String ans){
    //base case
    if(str.length() == 0){
      System.out.println(ans);
      return;
    }
    //recursive case
    for(int i=0;i<str.length();i++){ //T.C -->O(n*n)
      char curr = str.charAt(i);
      //"abcde" --> "ab" + "de"
      String newString = str.substring(0,i) + str.substring(i+1); // "ab" + "de" 
      findPermutation(newString, ans+curr);//
    }
  }
  public static void main(String[] args) {
      String str = "abc";
      findPermutation(str,"");
  }
}