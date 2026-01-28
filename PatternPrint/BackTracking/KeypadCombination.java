public class KeypadCombination{
  
  public static void combination(String str, String [] keypad, String res){
    //base case
     if(str.length()==0){
      System.out.print(res +" ");
      return;
     }
    //recursive
    int currnum = str.charAt(0) - '0';
    String currchoice = keypad[currnum];
    for(int i=0;i<currchoice.length();i++){
      combination(str.substring(1), keypad, res + currchoice.charAt(i));
    }
  }
  public static void main(String [] args){
   String str = "23";
   String [] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
   combination(str, keypad,"");
  }
}